package krungthai.gm.rcm.gateway.service.controller.auth;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.FeignException;
import jakarta.servlet.http.HttpServletRequest;
import krungthai.gm.rcm.gateway.service.business.UserAccountBusiness;
import krungthai.gm.rcm.gateway.service.common.FieldConstants;
import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.config.AuthConfig;
import krungthai.gm.rcm.gateway.service.config.BasicAuthRequestInterceptor;
import krungthai.gm.rcm.gateway.service.controller.auth.vm.OAuth2RefreshTokenRequestVM;
import krungthai.gm.rcm.gateway.service.controller.auth.vm.OAuth2RevokeTokenRequestVM;
import krungthai.gm.rcm.gateway.service.controller.auth.vm.OAuth2TokenRequestVM;
import krungthai.gm.rcm.gateway.service.dto.ResponseCodeDTO;
import krungthai.gm.rcm.gateway.service.dto.ResponseTokenDTO;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import krungthai.gm.rcm.gateway.service.exception.InactiveAccountException;
import krungthai.gm.rcm.gateway.service.remote.auth.AuthApi;
import krungthai.gm.rcm.gateway.service.service.ActivityLogService;
import krungthai.gm.rcm.gateway.service.service.UserAccountService;
import krungthai.gm.rcm.gateway.service.service.UserAuthLogService;
import krungthai.gm.rcm.gateway.service.utils.CryptographerUtils;
import krungthai.gm.rcm.gateway.service.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.io.IOException;
import java.util.Objects;

import static krungthai.gm.rcm.gateway.service.common.FieldConstants.*;
import static krungthai.gm.rcm.gateway.service.common.GMRConstants.GEN_UUID;
import static krungthai.gm.rcm.gateway.service.common.enums.GrantType.AUTHORIZATION_CODE;
import static krungthai.gm.rcm.gateway.service.common.enums.GrantType.REFRESH_TOKEN;


@Slf4j
@RestController
@RequestMapping("/api/oauth2")
@RequiredArgsConstructor
public class AuthController {

    private final AuthConfig authConfig;

    private final AuthApi authApi;

    private final UserAccountService userAccountService;

    private final UserAuthLogService userAuthLogService;

    private final ActivityLogService activityLogService;

    private final UserAccountBusiness userAccountBusiness;

    private final BasicAuthRequestInterceptor basicAuthRequestInterceptor;

    private final ObjectMapper objectMapper;

    @PostMapping(value = "/login", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public Object login(@RequestParam String username, @RequestParam String password) throws Exception {
        if (username == null || username.isEmpty() || "null".equalsIgnoreCase(username)) {
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0001, USERNAME), ErrorCode.EC8004);
        }

        if (password == null || password.isEmpty() || "null".equalsIgnoreCase(password)) {
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0001, USERNAME), ErrorCode.EC8004);
        }

        log.info("Start Login");
        username = CryptographerUtils.decryptFromDatabase(username);
        ResponseEntity<String> response = authApi.login(username, CryptographerUtils.decryptFromDatabase(password));

        String setCookieHeader = response.getHeaders().getFirst("Set-Cookie");
        if (setCookieHeader == null) {
            throw new RuntimeException("Login response missing Set-Cookie header");
        }
        basicAuthRequestInterceptor.setCookie(setCookieHeader);

        log.info("Request authorize code api");
        ResponseCodeDTO authorize = authApi.authorize(
                authConfig.getClientId(),
                authConfig.getResponseType(),
                authConfig.getScope(),
                "query",
                authConfig.getRedirectUri()
        );

        log.info("Request token api");
        Object responseToken = authApi.getToken(new OAuth2TokenRequestVM(
                AUTHORIZATION_CODE.getValue(),
                authorize.code(),
                authConfig.getRedirectUri(),
                authConfig.getClientId(),
                authConfig.getClientSecret(),
                authConfig.getScope()
        ));

        String jsonResponse = objectMapper.writeValueAsString(responseToken);
        ResponseTokenDTO responseTokenDTO = objectMapper.readValue(jsonResponse, ResponseTokenDTO.class);

        if (!userAccountService.isAdmUser(username)) {
            HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();

            String remoteAdd = activityLogService.getClientIp(request);
            String remoteHost = activityLogService.getRemoteHost(request);
            String remotePort = activityLogService.getRemotePort(request);
            String userAgent = activityLogService.getUserAgent(request);
            String device = activityLogService.getDevice(request);

            userAuthLogService.saveUserAuthLogIn(
                    responseTokenDTO.accessToken(),
                    username,
                    remoteAdd,
                    remoteHost,
                    remotePort,
                    userAgent,
                    device,
                    MDC.get(GEN_UUID)
            );
        }

        log.info("Start user me");
        if (responseTokenDTO.accessToken() != null) {
            userAccountBusiness.userMeProcess(username, responseTokenDTO.accessToken(), MDC.get(GEN_UUID));
        }

        log.info("Login success with user [{}]", username);
        return responseTokenDTO;
    }

    @PostMapping(value = "/revoke", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<String> revoke(@RequestParam String token, @RequestParam String tokenType) throws ErrorException {
        if (token == null || token.isEmpty() || token.equalsIgnoreCase("null")) {
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0001, TOKEN), ErrorCode.EC8004);
        }

        if (tokenType == null || tokenType.isEmpty() || tokenType.equalsIgnoreCase("null")) {
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0001, TOKEN_TYPE), ErrorCode.EC8004);
        }

        userAuthLogService.saveUserAuthLogout(JwtUtils.getJti(token), "Log out", MDC.get(GEN_UUID));

        log.info("Request revoke token api with username {}", JwtUtils.getUsername(token));
        return authApi.revokeToken(new OAuth2RevokeTokenRequestVM(token, tokenType));
    }

    @PostMapping(value = "/refresh/token", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseTokenDTO refresh(@RequestParam String refreshToken) throws JsonProcessingException, ErrorException {
        if(refreshToken == null || refreshToken.isEmpty() || refreshToken.equalsIgnoreCase("null")){
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0001, FieldConstants.REFRESH_TOKEN), ErrorCode.EC8004);
        }

        ResponseTokenDTO responseTokenDTO = null;
        try {
            Object response = authApi.getRefreshToken(new OAuth2RefreshTokenRequestVM(REFRESH_TOKEN.getValue()
                    , refreshToken
                    , authConfig.getClientId()
                    , authConfig.getClientSecret()));

            String jsonResponse = objectMapper.writeValueAsString(response);
            responseTokenDTO = objectMapper.readValue(jsonResponse, ResponseTokenDTO.class);
        } catch (FeignException e) {
            if (e.status() != -1 && HttpStatus.valueOf(e.status()) == HttpStatus.BAD_REQUEST) {
                String body = e.contentUTF8();
                if (body.contains("expired")) {
                    throw new InactiveAccountException(body);
                }
            } else {
                throw e;
            }
        }
        return responseTokenDTO;
    }

}
