package krungthai.gm.rcm.gateway.service.handler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.utils.DateTimeUtils;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;
import java.util.Objects;

import static krungthai.gm.rcm.gateway.service.common.GMRConstants.GEN_UUID;
import static krungthai.gm.rcm.gateway.service.exception.ErrorCode.EC9500;


@Slf4j
@Component
public class CustomAsyncExceptionHandler implements AsyncUncaughtExceptionHandler {

    @SneakyThrows
    @Override
    public void handleUncaughtException(Throwable throwable, Method method, Object... params) {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            HttpServletResponse response = attributes.getResponse();

            String uuid = (String) request.getAttribute(GEN_UUID);
            String message = "Exception occurred in async method: " + method.getName();
            String path = request.getRequestURI();
            Objects.requireNonNull(response).setHeader("gm-retail-async-reason", ErrorFactory.build(EC9500).getDesc());
            response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
            response.setContentType("application/json;charset=UTF-8");
            // Construct the JSON response
            String jsonResponse =
                    String.format("{\"topic\": \"%s\", \"timestamp\": \"%s\", \"status\": \"%s\", \"path\": \"%s\", \"responseCode\": %d, \"responseId\": \"%s\", \"responseMessage\": \"%s\"}",
                            ErrorFactory.build(EC9500).getDesc(), DateTimeUtils.getLongDate(), HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(), path, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            uuid, message);
            response.getWriter().write(jsonResponse);
            log.warn(jsonResponse);
            throwable.printStackTrace();
        } else {
            log.error("Request attributes are not available.");
        }
    }
}
