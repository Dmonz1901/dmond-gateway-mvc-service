package krungthai.gm.rcm.gateway.service.config;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.security.oauth2.core.DefaultOAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.server.resource.introspection.OpaqueTokenIntrospector;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.Map;

public class SimpleOpaqueTokenIntrospector implements OpaqueTokenIntrospector {

    private final String introspectionUri;
    private final String clientId;
    private final String clientSecret;
    private final RestTemplate restTemplate;

    public SimpleOpaqueTokenIntrospector(String introspectionUri, String clientId, String clientSecret) {
        this.introspectionUri = introspectionUri;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.restTemplate = new RestTemplate();
    }

    @Override
    public OAuth2AuthenticatedPrincipal introspect(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(clientId, clientSecret);
        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("token", token);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(body, headers);
        Map<String, Object> response = restTemplate.postForObject(introspectionUri, entity, Map.class);

        if (response == null || !Boolean.TRUE.equals(response.get("active"))) {
            throw new OAuth2AuthenticationException("Token is invalid");
        }

        return new DefaultOAuth2AuthenticatedPrincipal(
                (String) response.get("sub"),
                response,
                Collections.emptyList()
        );
    }
}
