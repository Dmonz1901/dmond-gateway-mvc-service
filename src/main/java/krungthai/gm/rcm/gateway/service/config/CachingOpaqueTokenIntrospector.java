package krungthai.gm.rcm.gateway.service.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.oauth2.core.DefaultOAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.server.resource.introspection.OpaqueTokenIntrospector;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Map;

public class CachingOpaqueTokenIntrospector implements OpaqueTokenIntrospector {

    private final OpaqueTokenIntrospector delegate;
    private final RedisTemplate<String, Map<String, Object>> redisTemplate;
    private final Duration ttl;

    public CachingOpaqueTokenIntrospector(OpaqueTokenIntrospector delegate,
                                          @Qualifier("redisTemplateOAuth2") RedisTemplate<String, Map<String, Object>> redisTemplate,
                                          Duration ttl) {
        this.delegate = delegate;
        this.redisTemplate = redisTemplate;
        this.ttl = ttl;
    }

    @Override
    public OAuth2AuthenticatedPrincipal introspect(String token) {
        try {
            Map<String, Object> cached = redisTemplate.opsForValue().get(token);
            if (cached != null) {
                return new DefaultOAuth2AuthenticatedPrincipal(
                        (String) cached.get("name"),
                        cached,
                        new ArrayList<>()
                );
            }

            OAuth2AuthenticatedPrincipal principal = delegate.introspect(token);
            redisTemplate.opsForValue().set(token, principal.getAttributes(), ttl);
            return principal;
        } catch (org.springframework.security.oauth2.server.resource.InvalidBearerTokenException ex) {
            // handle 401
            throw new org.springframework.security.oauth2.server.resource.InvalidBearerTokenException(
                    ex.getMessage()
            );
        } catch (OAuth2AuthenticationException ex) {
            // handle error อื่น ๆ
            throw new OAuth2AuthenticationException(ex.getMessage());
        }
    }
}