package krungthai.gm.rcm.gateway.service.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import krungthai.gm.rcm.gateway.service.service.UserAccountService;
import krungthai.gm.rcm.gateway.service.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.slf4j.MDC;
import org.springframework.http.HttpHeaders;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Objects;

import static krungthai.gm.rcm.gateway.service.common.GMRConstants.AUTHORIZATION;
import static krungthai.gm.rcm.gateway.service.common.GMRConstants.GEN_UUID;

@RequiredArgsConstructor
public class AuthForwardInterceptor implements RequestInterceptor {

    private final UserAccountService userAccountService;

    @Override
    public void apply(RequestTemplate template) {
        HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();
        String token = request.getHeader(AUTHORIZATION);
        String username = JwtUtils.getUsername(token);
        template.header(HttpHeaders.AUTHORIZATION, request.getHeader(HttpHeaders.AUTHORIZATION));
        template.header("X-REQUEST-ID", MDC.get(GEN_UUID));
        template.header("username", userAccountService.isAdmUser(username) ? "system" : username);
    }
}