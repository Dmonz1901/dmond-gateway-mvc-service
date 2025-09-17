package krungthai.gm.rcm.gateway.service.common;

public class GMRConstants {

    public static final String AUTHORIZATION = "Authorization";
    public static final String UNAUTHORIZED = "Unauthorized";
    public static final String AUTH_FAIL = "Auth Fail";

    //Status
    public static final String SUCCESS = "SUCCESS";
    public static final String ERROR = "ERROR";
    public static final String FAIL = "FAIL";
    public static final String WAIT = "WAIT";
    public static final String CANCEL = "CANCEL";
    public static final String WARNING = "WARNING";
    public static final String GEN_UUID = "UUID";

    private GMRConstants() {
        throw new IllegalStateException("CBOConstants class");
    }

}
