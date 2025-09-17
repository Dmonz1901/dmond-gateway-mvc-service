package krungthai.gm.rcm.gateway.service.service;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import jakarta.servlet.http.HttpServletRequest;
import krungthai.gm.rcm.gateway.service.model.ActivityLog;
import krungthai.gm.rcm.gateway.service.repository.JdbcActivityLogRepository;
import krungthai.gm.rcm.gateway.service.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import static krungthai.gm.rcm.gateway.service.common.GMRConstants.AUTHORIZATION;


@Slf4j
@Service
@RequiredArgsConstructor
public class ActivityLogServiceImpl implements ActivityLogService {

    public static final String X_FORWARDED_FOR = "X-FORWARDED-FOR";
    public static final String USER_AGENT = "User-Agent";

    private final JdbcActivityLogRepository jdbcActivityLogRepository;

    @Override
    public void saveLogActivityLog(ActivityLog activityLog) {
        jdbcActivityLogRepository.insertActivityLog(activityLog);
    }

    @Override
    public ObjectMapper getJacksonObjectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.findAndRegisterModules();
        objectMapper.configure(
                SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        return objectMapper;
    }

    @Override
    public String getClientIp(HttpServletRequest request) {

        String remoteAddr = "";

        if (request != null) {
            remoteAddr = request.getHeader(X_FORWARDED_FOR);
            if (remoteAddr == null || remoteAddr.isEmpty()) {
                remoteAddr = request.getRemoteAddr();
            }
        }

        return remoteAddr;
    }

    @Override
    public String getUserName(HttpServletRequest request) {
        String token = request.getHeader(AUTHORIZATION);
        return JwtUtils.getUsername(token);
    }

    @Override
    public String getRemoteHost(HttpServletRequest request) {
        String remoteHost = "";

        if (request != null) {
            remoteHost = request.getHeader(X_FORWARDED_FOR);
            if (remoteHost == null || remoteHost.isEmpty()) {
                remoteHost = request.getRemoteHost();
            }
        }

        return remoteHost;
    }

    @Override
    public String getRemotePort(HttpServletRequest request) {
        String remotePort = "";

        if (request != null) {
            remotePort = request.getHeader(X_FORWARDED_FOR);
            if (remotePort == null || remotePort.isEmpty()) {
                remotePort = String.valueOf(request.getRemotePort());
            }
        }
        return remotePort;
    }

    @Override
    public String getUserAgent(HttpServletRequest request) {
        String userAgent = "";
        if (request != null) {
            userAgent = request.getHeader(USER_AGENT);
        }
        return userAgent;
    }

    @Override
    public String getDevice(HttpServletRequest request) {
        String isMobile = "MOBILE";
        String isPhone = "PHONE";
        String isTablet = "TABLET";
        String isPc = "PC";
        String userAgent = request.getHeader(USER_AGENT).toUpperCase();
        if (userAgent.contains(isMobile)) {
            if (!userAgent.contains(isPhone))
                return isMobile;
            else {
                return isTablet;
            }
        }
        return isPc;
    }
}
