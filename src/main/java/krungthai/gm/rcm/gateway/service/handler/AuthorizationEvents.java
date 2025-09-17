package krungthai.gm.rcm.gateway.service.handler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import krungthai.gm.rcm.gateway.service.utils.DateTimeUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.http.HttpStatus;
import org.springframework.security.authorization.event.AuthorizationDeniedEvent;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.io.IOException;

import static krungthai.gm.rcm.gateway.service.common.GMRConstants.GEN_UUID;

@Component
@Slf4j
@RequiredArgsConstructor
public class AuthorizationEvents {

    @EventListener
    public void onFailure(AuthorizationDeniedEvent deniedEvent) throws IOException {
        String username = deniedEvent.getAuthentication().get().getName();
        String decision = deniedEvent.getAuthorizationDecision().toString();
        String message = "Authorization failed for the user : " + username + " due to : " + decision;
        log.error(message);

        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs == null) {
            log.error("No request context available.");
            return;
        }

        HttpServletRequest request = attrs.getRequest();
        HttpServletResponse response = attrs.getResponse();

        String uuid = (String) request.getAttribute(GEN_UUID);

        // Populate dynamic values
        String path = request.getRequestURI();
        response.setHeader("gm-retail-denied-reason", "Authorization Failed");
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType("application/json;charset=UTF-8");
        // Construct the JSON response
        String jsonResponse =
                String.format("{\"topic\": \"%s\", \"timestamp\": \"%s\", \"status\": \"%s\", \"path\": \"%s\", \"responseCode\": %d, \"responseId\": \"%s\", \"responseMessage\": \"%s\"}",
                        ErrorFactory.build(ErrorCode.EC9401).getDesc(), DateTimeUtils.getLongDate(), HttpStatus.UNAUTHORIZED.getReasonPhrase(), path, HttpStatus.UNAUTHORIZED.value(), uuid, message);
        response.getWriter().write(jsonResponse);
    }

}
