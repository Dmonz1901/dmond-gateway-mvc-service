package krungthai.gm.rcm.gateway.service.handler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import krungthai.gm.rcm.gateway.service.utils.DateTimeUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.event.AbstractAuthenticationFailureEvent;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.io.IOException;

import static krungthai.gm.rcm.gateway.service.common.GMRConstants.GEN_UUID;


@Component
@Slf4j
public class AuthenticationEvents {

    @EventListener
    public void onFailure(AbstractAuthenticationFailureEvent failureEvent) throws IOException {
        String username = failureEvent.getAuthentication().getName();
        String message = failureEvent.getException().getMessage();
        log.error("Login failed for the user : {} due to : {}", username, message);

        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs == null) {
            log.error("No request context available.");
            return;
        }

        HttpServletRequest request = attrs.getRequest();
        HttpServletResponse response = attrs.getResponse();

        String uuid = (String) request.getAttribute(GEN_UUID);
        String path = request.getRequestURI();

        response.setHeader("gm-retail-authentication-failed-reason", "Authentication Failed");
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType("application/json;charset=UTF-8");

        String jsonResponse =
                String.format("{\"topic\": \"%s\", \"timestamp\": \"%s\", \"status\": \"%s\", \"path\": \"%s\", \"responseCode\": %d, \"responseId\": \"%s\",\"responseMessage\": \"%s\"}",
                        ErrorFactory.build(ErrorCode.EC8012).getDesc(), DateTimeUtils.getLongDate(), HttpStatus.UNAUTHORIZED.getReasonPhrase(), path, HttpStatus.UNAUTHORIZED.value(), uuid, message);
        response.getWriter().write(jsonResponse);
    }
}
