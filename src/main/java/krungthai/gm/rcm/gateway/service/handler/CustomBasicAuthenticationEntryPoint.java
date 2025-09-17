package krungthai.gm.rcm.gateway.service.handler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import krungthai.gm.rcm.gateway.service.utils.DateTimeUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.io.IOException;

import static krungthai.gm.rcm.gateway.service.common.GMRConstants.GEN_UUID;

@Slf4j
public class CustomBasicAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)
            throws IOException {
        String uuid = (String) request.getAttribute(GEN_UUID);
        // Populate dynamic values
        String message = (authException != null && authException.getMessage() != null) ? authException.getMessage()
                : "Unauthorized";
        String path = request.getRequestURI();
        response.setHeader("gm-retail-authentication-failed-reason", "Authentication failed");
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType("application/json;charset=UTF-8");
        // Construct the JSON response
        String jsonResponse =
                String.format("{\"topic\": \"%s\", \"timestamp\": \"%s\", \"status\": \"%s\", \"path\": \"%s\", \"responseCode\": %d, \"responseId\": \"%s\", \"responseMessage\": \"%s\"}",
                        ErrorFactory.build(ErrorCode.EC8012).getDesc(), DateTimeUtils.getLongDate(), HttpStatus.UNAUTHORIZED.getReasonPhrase(), path, HttpStatus.UNAUTHORIZED.value(), uuid, message);
        response.getWriter().write(jsonResponse);
        log.warn(jsonResponse);
    }

}
