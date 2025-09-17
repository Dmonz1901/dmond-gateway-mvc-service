package krungthai.gm.rcm.gateway.service.controller.constant;


import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import krungthai.gm.rcm.gateway.service.remote.constant.ConstantConfigApi;
import krungthai.gm.rcm.gateway.service.service.UserAccountService;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/redis")
public class RedisContoller {

    private final UserAccountService userAccountService;

    private final ConstantConfigApi constantConfigApi;

    @PostMapping(value = "/clear-all")
    public Object clearAll() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            Object response = constantConfigApi.clearAll();
            log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
            return response;
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping(value = "/clear-me-user")
    public Object clearMeUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            Object response = constantConfigApi.clearMeUser();
            log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
            return response;
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping(value = "/clear-oauth")
    public Object clearOauth() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            Object response = constantConfigApi.clearOauth();
            log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
            return response;
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }


}
