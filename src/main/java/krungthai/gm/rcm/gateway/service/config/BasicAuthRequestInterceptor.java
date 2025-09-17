package krungthai.gm.rcm.gateway.service.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static krungthai.gm.rcm.gateway.service.common.GMRConstants.AUTHORIZATION;
import static krungthai.gm.rcm.gateway.service.common.GMRConstants.GEN_UUID;


@Component
public class BasicAuthRequestInterceptor implements RequestInterceptor {

    @Value("${spring.security.oauth2.client-id}")
    private String clientId;

    @Value("${spring.security.oauth2.client-secret}")
    private String clientSecret;

    private String cookie;

    public void setCookie(String setCookieHeader) {
        // Split the Set-Cookie header by semicolon
        String[] cookies = setCookieHeader.split(";");

        // Find the JSESSIONID part
        for (String result : cookies) {
            result = result.trim(); // Trim any leading or trailing whitespace
            if (result.startsWith("GM_RETAILS_SESSION=")) {
                this.cookie = result; // Store only the JSESSIONID part
                break; // Exit the loop once found
            }
        }
    }


    @Override
    public void apply(RequestTemplate requestTemplate) {
        String auth = clientId + ":" + clientSecret;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
        requestTemplate.header(AUTHORIZATION, "Basic " + encodedAuth);
        requestTemplate.header("X-REQUEST-ID", MDC.get(GEN_UUID));
        requestTemplate.query(null);
        if (cookie != null) {
            requestTemplate.header("Cookie", cookie);
        }
    }
}
