package krungthai.gm.rcm.gateway.service.handler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.controller.auth.vm.OAuth2RevokeTokenRequestVM;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import krungthai.gm.rcm.gateway.service.remote.auth.AuthApi;
import krungthai.gm.rcm.gateway.service.service.UserAuthLogService;
import krungthai.gm.rcm.gateway.service.utils.DateTimeUtils;
import krungthai.gm.rcm.gateway.service.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.session.SessionInformation;
import org.springframework.security.web.session.SessionInformationExpiredEvent;
import org.springframework.security.web.session.SessionInformationExpiredStrategy;

import java.io.IOException;

import static krungthai.gm.rcm.gateway.service.common.GMRConstants.AUTHORIZATION;
import static krungthai.gm.rcm.gateway.service.common.GMRConstants.GEN_UUID;


@Slf4j
@RequiredArgsConstructor
public class CustomExpiredSessionHandler implements SessionInformationExpiredStrategy {

    private final UserAuthLogService userAuthLogService;

    private final AuthApi authApi;

    @Override
    public void onExpiredSessionDetected(SessionInformationExpiredEvent event) throws IOException {
        HttpServletRequest request = event.getRequest();
        HttpServletResponse response = event.getResponse();
        SessionInformation sessionInformation = event.getSessionInformation();

        String accessToken = request.getHeader(AUTHORIZATION);
        String jti = JwtUtils.getJti(accessToken);
        userAuthLogService.saveUserAuthLogout(jti, "Concurrent Login", MDC.get(GEN_UUID));

        // ทำการ logout หรือแจ้งเตือนผู้ใช้ที่ session เก่าถูกบังคับ logout
        if (sessionInformation != null) {
            // ทำการบันทึกการ logout หรือจัดการตามต้องการ เช่น log หรือแจ้งเตือน
            String token = accessToken.substring(7);
            authApi.revokeToken(new OAuth2RevokeTokenRequestVM(token, "access_token"));
            // ทำการบังคับ logout session เก่า
            sessionInformation.expireNow();  // Expire session เก่า
        }

        Object principal = sessionInformation.getPrincipal();

        String uuid = (String) request.getAttribute(GEN_UUID);

        // Crafting a message with session information
        String message = String.format("Session expired due to concurrent login. User: %s", principal);

        String path = request.getRequestURI();
        response.setHeader("gm-retail-denied-reason", HttpStatus.UNAUTHORIZED.name());
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType("application/json;charset=UTF-8");

        // Construct the JSON response
        String jsonResponse =
                String.format("{\"topic\": \"%s\", \"timestamp\": \"%s\", \"status\": \"%s\", \"path\": \"%s\", \"responseCode\": %d, \"responseId\": \"%s\", \"responseMessage\": \"%s\"}",
                        ErrorFactory.build(ErrorCode.EC9401).getDesc(), DateTimeUtils.getLongDate(), HttpStatus.UNAUTHORIZED.getReasonPhrase(), path, HttpStatus.UNAUTHORIZED.value(),
                        uuid, message);
        response.getWriter().write(jsonResponse);
        log.warn(jsonResponse);
    }

}
