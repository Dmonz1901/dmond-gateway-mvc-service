package krungthai.gm.rcm.gateway.service.controller.constant;


import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import krungthai.gm.rcm.gateway.service.exception.ErrorException;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/message")
public class MessageContoller {

    private final UserAccountService userAccountService;

    private final ConstantConfigApi constantConfigApi;

    @PostMapping(value = "/load-message-into-redis")
    public Object loadMessageIntoRedis() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            Object response = constantConfigApi.loadMessageIntoRedis();
            log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
            return response;
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping(value = "/clear-message")
    public Object clearMessage() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            Object response = constantConfigApi.clearMessage();
            log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
            return response;
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping("/code")
    public Object getMessageByCode(@RequestParam String code) throws ErrorException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            return constantConfigApi.getMessageByCode(code.toUpperCase());
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }

    @PostMapping("/list")
    public Object getAllMessage() throws ErrorException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userAccountService.isAdmUser(authentication.getName())) {
            return constantConfigApi.getAllMessage();
        } else {
            throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());
        }
    }
}
