package krungthai.gm.rcm.gateway.service.exception;

import org.springframework.security.core.AuthenticationException;

public class InactiveAccountException extends AuthenticationException {
    public InactiveAccountException(String msg) {
        super(msg);
    }
}
