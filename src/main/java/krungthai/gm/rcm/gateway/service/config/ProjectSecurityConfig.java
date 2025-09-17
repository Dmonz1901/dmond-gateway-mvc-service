package krungthai.gm.rcm.gateway.service.config;

import krungthai.gm.rcm.gateway.service.handler.CustomAccessDeniedHandler;
import krungthai.gm.rcm.gateway.service.handler.CustomExpiredSessionHandler;
import krungthai.gm.rcm.gateway.service.remote.auth.AuthApi;
import krungthai.gm.rcm.gateway.service.service.UserAuthLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.oauth2.server.resource.introspection.OpaqueTokenIntrospector;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class ProjectSecurityConfig {

    @Value("${spring.security.oauth2.resource-server.opaque.introspection-uri}")
    String introspectionUri;

    @Value("${spring.security.oauth2.client-id}")
    String clientId;

    @Value("${spring.security.oauth2.client-secret}")
    String clientSecret;

    private final UserAuthLogService userAuthLogService;

    private final AuthApi authApi;

    private final RedisTemplate<String, Map<String, Object>> redisTemplate;

    public ProjectSecurityConfig(UserAuthLogService userAuthLogService, AuthApi authApi, @Qualifier("redisTemplateOAuth2") RedisTemplate<String, Map<String, Object>> redisTemplate) {
        this.userAuthLogService = userAuthLogService;
        this.authApi = authApi;
        this.redisTemplate = redisTemplate;
    }

    @Bean
    public OpaqueTokenIntrospector cachingIntrospector() {
        OpaqueTokenIntrospector delegate = new SimpleOpaqueTokenIntrospector(introspectionUri, clientId, clientSecret);
        return new CachingOpaqueTokenIntrospector(delegate, redisTemplate, Duration.ofMinutes(5));
    }

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http,
                                                   OpaqueTokenIntrospector cachingIntrospector) throws Exception {
        http
//                .sessionManagement(sessionConfig -> {
//                    sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
//                    sessionConfig.maximumSessions(1)
//                            .maxSessionsPreventsLogin(true) // Prevents new login if maximum sessions reached
//                            .expiredSessionStrategy(new CustomExpiredSessionHandler(userAuthLogService, authApi));
//                })
                .cors(corsConfig -> corsConfig.configurationSource(request -> {
                    CorsConfiguration config = new CorsConfiguration();
                    config.setAllowedOrigins(List.of("http://localhost:3000"));
                    config.setAllowedMethods(List.of("GET", "POST"));
                    config.setAllowCredentials(true);
                    config.setAllowedHeaders(List.of("*"));
                    config.setExposedHeaders(List.of("Authorization"));
                    config.setMaxAge(3600L);
                    return config;
                }))
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers("/actuator/health", "/api/oauth2/**").permitAll()
                        .anyRequest().authenticated());
        http.oauth2ResourceServer(oauth2 -> oauth2
                .opaqueToken(token -> token
                        .introspector(cachingIntrospector)
                        .authenticationConverter(new KeycloakOpaqueRoleConverter())
                )
        );
        http.exceptionHandling(ehc -> ehc.accessDeniedHandler(new CustomAccessDeniedHandler()));

        http.headers(headers -> headers
                .contentSecurityPolicy(csp -> csp.policyDirectives("default-src 'self'; script-src 'self'; object-src 'none'; frame-ancestors 'none'; style-src 'self'; font-src 'self'; img-src 'self' data:; connect-src 'self'"))
                .defaultsDisabled()
                .contentTypeOptions(withDefaults())
                .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin)
                .httpStrictTransportSecurity(hsts -> hsts
                        .includeSubDomains(true)
                        .maxAgeInSeconds(31536000))
        );

        return http.build();
    }

    @Bean
    public CustomExpiredSessionHandler customExpiredSessionHandler() {
        return new CustomExpiredSessionHandler(userAuthLogService, authApi);
    }

    @Bean
    public SessionRegistry sessionRegistry() {
        return new SessionRegistryImpl();
    }

}
