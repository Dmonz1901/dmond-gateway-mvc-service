package krungthai.gm.rcm.gateway.service.exception;

import lombok.Getter;

@Getter
public class ErrorException extends BaseException {

    public ErrorException(String message) {
        super(message);
    }

    public ErrorException(Error error) {
        super(error);
    }

    public ErrorException(Error error, ErrorCode topic) {
        super(error, topic);
    }

    public static ErrorException someErrorRequest() {
        return new ErrorException(new Error());
    }

}
