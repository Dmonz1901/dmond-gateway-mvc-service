package krungthai.gm.rcm.gateway.service.aop;

import jakarta.servlet.http.HttpServletRequest;
import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.business.UserAccountBusiness;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import krungthai.gm.rcm.gateway.service.exception.InactiveAccountException;
import krungthai.gm.rcm.gateway.service.redis.model.MeUserAccountModel;
import krungthai.gm.rcm.gateway.service.remote.admin.ManageUserMeApi;
import krungthai.gm.rcm.gateway.service.service.UserAccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Objects;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class GMSecuredAOP {

    private final UserAccountBusiness userAccountBusiness;

    private final UserAccountService userAccountService;

    private final ManageUserMeApi manageUserMeApi;

    @Pointcut("@annotation(krungthai.gm.rcm.gateway.service.annotation.GMSecured)")
    public void pointcutGMESecured() {
    }

    @Around(value = "pointcutGMESecured()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        log.info("*********** Start GMSecured *********** ");
        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        MeUserAccountModel meUserAccountModel = userAccountBusiness.findByUsername(authentication.getName());

        Object result = null;
        Object[] args = point.getArgs();
        MethodSignature signature = (MethodSignature) point.getSignature();
        boolean canAccess = false;
        if (!userAccountService.isAdmUser(authentication.getName())) {
            if (!ObjectUtils.isEmpty(meUserAccountModel)) {
                if (!meUserAccountModel.isActive()) {
                    throw new InactiveAccountException("your user account is inactive");
                }
                canAccess = process(signature, meUserAccountModel, canAccess);
            }

            if (!canAccess) throw new AccessDeniedException(ErrorFactory.build(ErrorCode.EC8013).getDesc());

            HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();
            log.info("Request path: {}", request.getRequestURI());
        }

        log.info("Processing...");
        result = point.proceed(args);

        log.info("*********** End GMSecured *********** ");
        return result;
    }

    private boolean process(MethodSignature signature, MeUserAccountModel meUserAccountModel, boolean canAccess) {
        if (signature == null) {
            return false;
        }

        Method method = signature.getMethod();
        GMSecured roleSecure = method.getAnnotation(GMSecured.class);
        GMSecuredMenu[] menus = roleSecure.menu();
        Action[] actions = roleSecure.action();

        return Arrays.stream(menus)
                .anyMatch(menu ->
                        (!ObjectUtils.isEmpty(meUserAccountModel.getMainMenu()) && isCanAccessScreen(meUserAccountModel, menu, actions)) ||
                                (!ObjectUtils.isEmpty(meUserAccountModel.getScreenMenu()) && isCanAccessMenu(meUserAccountModel, menu, actions))
                );
    }

    private static boolean isCanAccessMenu(MeUserAccountModel meUserAccountModel, GMSecuredMenu menu, Action[] actions) {
        return meUserAccountModel.getMainMenu().stream().filter(dto -> dto.menuCode().equalsIgnoreCase(menu.value().getValue())
                && dto.actionCode() != null).anyMatch(dto -> dto.actionCode().stream().anyMatch(Arrays.asList(actions)::contains));
    }

    private static boolean isCanAccessScreen(MeUserAccountModel meUserAccountModel, GMSecuredMenu menu, Action[] actions) {
        return meUserAccountModel.getScreenMenu().stream().filter(dto -> dto.menuCode().equalsIgnoreCase(menu.value().getValue())
                && dto.actionCode() != null).anyMatch(dto -> dto.actionCode().stream().anyMatch(Arrays.asList(actions)::contains));
    }


}
