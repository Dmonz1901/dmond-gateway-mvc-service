package krungthai.gm.rcm.gateway.service.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "spring.security.oauth2")
public class AuthConfig {
    private String clientId;

    private String clientSecret;

    private String grantType;

    private String responseType;

    private String scope;

    private String redirectUri;

}
