package krungthai.gm.rcm.gateway.service.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class BaseException extends Exception {

    private ErrorCode topic;

    private Error error;

    protected BaseException(String message) {
        super(message);
    }

    protected BaseException(Error error, ErrorCode topic) {
        setError(error);
        setTopic(topic);
    }

    protected BaseException(Error error) {
        setError(error);
    }

}
