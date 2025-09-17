package krungthai.gm.rcm.gateway.service.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import krungthai.gm.rcm.gateway.service.model.ActivityLog;

public interface ActivityLogService {

    void saveLogActivityLog(ActivityLog activityLog);

    ObjectMapper getJacksonObjectMapper();

    String getClientIp(HttpServletRequest request);

    String getUserName(HttpServletRequest request);

    String getRemoteHost(HttpServletRequest request);

    String getRemotePort(HttpServletRequest request);

    String getUserAgent(HttpServletRequest request);

    String getDevice(HttpServletRequest request);

}
