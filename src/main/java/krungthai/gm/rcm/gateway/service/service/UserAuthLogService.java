package krungthai.gm.rcm.gateway.service.service;

public interface UserAuthLogService {

    void saveUserAuthLogIn(String token, String username, String remoteAdd, String remoteHost, String remotePort, String userAgent, String device, String requestId);

    void saveUserAuthLogout(String jti, String remark, String requestId);
}
