package krungthai.gm.rcm.gateway.service.component;

import krungthai.gm.rcm.gateway.service.business.MessageBusiness;
import krungthai.gm.rcm.gateway.service.exception.Error;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ErrorFactory {

    private static ErrorFactory instance;

    private final MessageBusiness messageBusiness;

    // Constructor injection + เก็บ instance ไว้ static field
    public ErrorFactory(MessageBusiness messageBusiness) {
        this.messageBusiness = messageBusiness;
        instance = this;
    }

    public static Error build(ErrorCode errorCode, Object... args) {
        return instance.buildInstance(errorCode, args);
    }

    public static Error build(String errorCode, String errorDesc) {
        return Error.builder()
                .code(errorCode)
                .desc(errorDesc)
                .build();
    }

    public static Error buildExternalService(ErrorCode errorCode, String fieldName, String errorMessage) {
        String formattedCode = String.format(errorCode.getCode(), fieldName);
        String rawDesc = null;
        try {
            rawDesc = instance.messageBusiness.getMessageDescByCode(errorCode.getCode());
        } catch (Exception e) {
            rawDesc = notFoundCode(errorCode, e);
        }
        String formattedDesc = String.format(rawDesc, errorMessage);
        return Error.builder()
                .code(formattedCode)
                .desc(formattedDesc)
                .build();
    }

    private static String notFoundCode(ErrorCode errorCode, Exception e) {
        log.warn("Cannot find message for code {}: {}", errorCode.getCode(), e.getMessage());
        return "Message not found for code: " + errorCode.getCode();
    }

    private Error buildInstance(ErrorCode errorCode, Object... args) {
        String rawMessage;
        try {
            rawMessage = messageBusiness.getMessageDescByCode(errorCode.getCode());
        } catch (Exception e) {
            rawMessage = notFoundCode(errorCode, e);
        }
        String formattedMessage = (args != null && args.length > 0) ? String.format(rawMessage, args) : rawMessage;

        return Error.builder()
                .code(errorCode.getCode())
                .desc(formattedMessage)
                .build();
    }
}