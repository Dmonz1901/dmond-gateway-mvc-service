package krungthai.gm.rcm.gateway.service.controller.system;


import krungthai.gm.rcm.gateway.service.business.DateBusiness;
import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.dto.ResponseDTO;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import krungthai.gm.rcm.gateway.service.redis.model.DateModel;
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
@RequestMapping("/api/system/date")
@RequiredArgsConstructor
public class DateRedisController {

    private final DateBusiness dateBusiness;
    private final UserAccountService userAccountService;

    @PostMapping("/clear")
    public void clearByPrefix() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            dateBusiness.clearByPrefix();
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping("/name")
    public ResponseDTO<DateModel> getDateValByDateNameForRedis(@RequestParam String name) throws ErrorException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            return new ResponseDTO<>(dateBusiness.getDateValByDateNameForRedis(name.toUpperCase()));
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping("/list")
    public ResponseDTO<List<DateModel>> getAllDateValues() throws ErrorException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            return new ResponseDTO<>(dateBusiness.getAllDateValues());
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping("/reload")
    public void reloadDate() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            dateBusiness.loadDateIntoRedis();
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }
}
