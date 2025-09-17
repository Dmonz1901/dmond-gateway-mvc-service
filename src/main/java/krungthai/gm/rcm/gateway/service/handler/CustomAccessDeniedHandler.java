package krungthai.gm.rcm.gateway.service.handler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import krungthai.gm.rcm.gateway.service.utils.DateTimeUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import java.io.IOException;

import static krungthai.gm.rcm.gateway.service.common.GMRConstants.GEN_UUID;

@Slf4j
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException {
        String uuid = (String) request.getAttribute(GEN_UUID);

        // Populate dynamic values
        String message = (accessDeniedException != null && accessDeniedException.getMessage() != null) ?
                accessDeniedException.getMessage() : "Access Denied";
        String path = request.getRequestURI();
        response.setHeader("gm-retail-denied-reason", "Access Denied");
        response.setStatus(HttpStatus.FORBIDDEN.value());
        response.setContentType("application/json;charset=UTF-8");
        // Construct the JSON response
        String jsonResponse =
                String.format("{\"topic\": \"%s\", \"timestamp\": \"%s\", \"status\": \"%s\", \"path\": \"%s\", \"responseCode\": %d, \"responseId\": \"%s\", \"responseMessage\": \"%s\"}",
                        ErrorFactory.build(ErrorCode.EC8011).getDesc(), DateTimeUtils.getLongDate(), HttpStatus.FORBIDDEN.getReasonPhrase(), path, HttpStatus.FORBIDDEN.value(),
                        uuid, message);
        response.getWriter().write(jsonResponse);
        log.warn(jsonResponse);
    }


}
