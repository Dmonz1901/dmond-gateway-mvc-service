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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/public-constant")
public class PublicConstantContoller {

    private final UserAccountService userAccountService;

    private final ConstantConfigApi constantConfigApi;

    @PostMapping(value = "/load-public-constant-into-redis")
    public Object loadPublicConstantIntoRedis() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            Object response = constantConfigApi.loadPublicConstantIntoRedis();
            log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
            return response;
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping(value = "/clear-public-constant")
    public Object clearPublicConstant() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            Object response = constantConfigApi.clearPublicConstant();
            log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
            return response;
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping(value = "/get-public-constant")
    public Object getAllPublicConstant() {
        Object response = constantConfigApi.getAllPublicConstant();
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
        return response;
    }

    @PostMapping(value = "/get-public-constant-redis")
    public Object getAllPublicConstantRedis() {
        Object response = constantConfigApi.getAllPublicConstantRedis();
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
        return response;
    }

    @PostMapping(value = "/get-public-constant-by-keys")
    public Object getAllPublicConstantByKeys(@RequestBody Object request) {
        Object response = constantConfigApi.getAllPublicConstantByKeys(request);
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
        return response;
    }


}
