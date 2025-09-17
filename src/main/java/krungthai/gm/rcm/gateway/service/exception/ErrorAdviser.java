package krungthai.gm.rcm.gateway.service.exception;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import feign.FeignException;
import jakarta.servlet.http.HttpServletRequest;
import krungthai.gm.rcm.gateway.service.common.GMRConstants;
import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.dto.ResponseDTO;
import krungthai.gm.rcm.gateway.service.utils.DateTimeUtils;
import krungthai.gm.rcm.gateway.service.utils.ExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import static krungthai.gm.rcm.gateway.service.exception.ErrorCode.*;

@ControllerAdvice
@Slf4j
@RequiredArgsConstructor
public class ErrorAdviser {

    private final ObjectMapper objectMapper;

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Object> handleHttpMessageNotReadableException(HttpServletRequest request, HttpMessageNotReadableException e) {
        ResponseDTO<String> response = new ResponseDTO<>();
        Error error = new Error();
        Throwable cause = e.getCause();

        if (cause != null) {
            switch (cause) {
                case InvalidFormatException formatException -> {
                    String targetType = formatException.getTargetType().getSimpleName();

                    error = ErrorFactory.build(EC0002, targetType);
                }
                case JsonMappingException jsonMappingException -> {
                    String targetType = jsonMappingException.getCause().getMessage();

                    error = ErrorFactory.build(EC0002, targetType);
                }
                default -> // Handle other cases of HttpMessageNotReadableException
                        error = ErrorFactory.build(EC0000, "Request cannot be processed");
            }
        }

        Error ec9422 = ErrorFactory.build(EC9422);
        String errorCode = error.getCode() != null ? error.getCode() : ec9422.getCode();
        String errorDesc = error.getDesc() != null ? error.getDesc() : ec9422.getDesc();

        response.setResponseDateTime(DateTimeUtils.getLongDate());
        response.setResponseCode(errorCode);
        response.setResponseMessage(errorDesc);
        response.setStatus(GMRConstants.ERROR);
        response.setTopic(ErrorFactory.build(EC8004).getDesc());

        log.error("[{}] {}", errorCode, errorDesc, e);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Object> handleDataAccessException(DataAccessException e) {
        String message = ExceptionUtils.buildMessage(e);

        ResponseDTO<String> response = new ResponseDTO<>();
        Error error = ErrorFactory.build(EC8006);
        response.setResponseDateTime(DateTimeUtils.getLongDate());
        response.setResponseCode(error.getCode()); // Use an appropriate error code
        response.setResponseMessage(error.getDesc());
        response.setStatus(GMRConstants.ERROR);
        response.setTopic(error.getDesc());

        log.error("[{}] {}", error.getCode(), error.getDesc());
        log.error("[Data Access Error] = {}", message, e);
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR); // Use an appropriate HTTP status
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleException(Exception e) {
        String message = ExceptionUtils.buildMessage(e);

        ResponseDTO<String> response = new ResponseDTO<>();
        Error error = ErrorFactory.build(EC9500);
        response.setResponseCode(error.getCode());
        response.setResponseMessage(error.getDesc());
        response.setStatus(GMRConstants.ERROR);

        log.error("[{}] {}", error.getCode(), error.getDesc());
        log.error("Exception occurred: {}", message, e);
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Object> handleNoHandlerFoundException(NoResourceFoundException e) {
        String message = ExceptionUtils.buildMessage(e);

        ResponseDTO<String> response = new ResponseDTO<>();
        Error error = ErrorFactory.build(EC9400);
        response.setResponseCode(error.getCode());
        response.setResponseMessage(e.getMessage() == null ? error.getDesc() : e.getMessage());
        response.setStatus(GMRConstants.FAIL);

        log.error("[{}] {}", error.getCode(), error.getDesc());
        log.error("Exception occurred: {}", message, e);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InactiveAccountException.class)
    public ResponseEntity<Object> handlerInactiveAccountException(HttpServletRequest request, InactiveAccountException ex) {
        String message = ExceptionUtils.buildMessage(ex);

        Error error = ErrorFactory.build(EC9401);
        ResponseDTO<String> response = new ResponseDTO<>();
        response.setResponseCode(error.getCode());
        response.setResponseMessage(ex.getMessage() != null ? ex.getMessage() : error.getDesc());
        response.setStatus(error.getDesc());

        log.error("[{}] {}", error.getCode(), error.getDesc());
        log.error("InactiveAccountException occurred: {}", message, ex);
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Object> handlerInactiveAccountException(HttpServletRequest request, AuthenticationException ex) {
        String message = ExceptionUtils.buildMessage(ex);

        Error error = ErrorFactory.build(EC9401);
        ResponseDTO<String> response = new ResponseDTO<>();
        response.setResponseCode(error.getCode());
        response.setResponseMessage(ex.getMessage() != null ? ex.getMessage() : error.getDesc());
        response.setStatus(error.getDesc());

        log.error("[{}] {}", error.getCode(), error.getDesc());
        log.error("AuthenticationException occurred: {}", message, ex);
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Object> handlerInactiveAccountException(HttpServletRequest request, AccessDeniedException ex) {
        String message = ExceptionUtils.buildMessage(ex);

        Error error = ErrorFactory.build(EC9403);
        ResponseDTO<String> response = new ResponseDTO<>();
        response.setResponseCode(error.getCode());
        response.setResponseMessage(ex.getMessage() != null ? ex.getMessage() : error.getDesc());
        response.setStatus(error.getDesc());

        log.error("[{}] {}", error.getCode(), error.getDesc());
        log.error("AccessDeniedException occurred: {}", message, ex);
        return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<Object> handleFeignException(FeignException e) {
        ResponseDTO<String> response = new ResponseDTO<>();
        Error ec9500 = ErrorFactory.build(EC9500);
        String statusCode = e.status() == -1 ? ec9500.getCode() : String.valueOf(HttpStatus.valueOf(e.status()).value());
        response.setResponseCode(statusCode);
        String responseBody = "";
        try {
            responseBody = e.contentUTF8() == null || e.contentUTF8().isEmpty() ? e.getMessage() : e.contentUTF8(); // Get the response body as a UTF-8 string
        } catch (Exception ex) {
            log.error("Error reading Feign response body: {}", ex.getMessage());
            responseBody = "Error reading Feign response body"; // Fallback message
        }

        response.setResponseMessage(responseBody);
        response.setStatus(GMRConstants.FAIL);

        log.error("FeignException occurred: {}",
                e.getMessage().replaceAll("password=[^&\\s]+", "password=****"));
        String httpStatusCode = e.status() == -1 ? String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()) : String.valueOf(HttpStatus.valueOf(e.status()).value());
        return new ResponseEntity<>(response, HttpStatus.valueOf(Integer.parseInt(httpStatusCode)));
    }

    @ExceptionHandler(ErrorException.class)
    public ResponseEntity<Object> handleErrorException(HttpServletRequest request, ErrorException e) {
        ResponseDTO<String> response = new ResponseDTO<>();
        response.setResponseDateTime(DateTimeUtils.getLongDate());
        response.setResponseCode(e.getError() != null ? e.getError().getCode() : EC9409.getCode());
        response.setResponseMessage(e.getError() != null ? e.getError().getDesc() : e.getMessage());
        response.setStatus(GMRConstants.FAIL);
        response.setTopic(e.getTopic() == null ? ErrorFactory.build(EC9998).getDesc() : ErrorFactory.build(e.getTopic()).getDesc());

        log.warn("[{}] {}", e.getError() != null ? e.getError().getCode() : EC9409.getCode()
                , e.getError() != null ? e.getError().getDesc() : e.getMessage());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
