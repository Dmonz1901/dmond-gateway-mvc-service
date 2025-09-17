package krungthai.gm.rcm.gateway.service.controller.system;

import krungthai.gm.rcm.gateway.service.business.ConstantBusiness;
import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.dto.ResponseDTO;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import krungthai.gm.rcm.gateway.service.redis.model.ConstantModel;
import krungthai.gm.rcm.gateway.service.service.UserAccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/system/constant")
@RequiredArgsConstructor
public class ConstantRedisController {

    private final ConstantBusiness constantBusiness;
    private final UserAccountService userAccountService;

    @PostMapping("/clear")
    public void clearByPrefix() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            constantBusiness.clearByPrefix();
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping("/key")
    public ResponseDTO<ConstantModel> findConfigValueByConfigKey(@RequestParam String key) throws ErrorException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            return new ResponseDTO<>(constantBusiness.findConfigValueByConfigKey(key.toUpperCase()));
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping("/list")
    public ResponseDTO<List<ConstantModel>> getAllConstant() throws ErrorException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            return new ResponseDTO<>(constantBusiness.getAllConstant());
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping("/reload")
    public void reloadConstant() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            constantBusiness.loadConstantIntoRedis();
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }
}
