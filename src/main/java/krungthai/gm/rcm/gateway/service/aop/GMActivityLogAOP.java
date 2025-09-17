package krungthai.gm.rcm.gateway.service.aop;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import krungthai.gm.rcm.gateway.service.annotation.GMActivityLog;
import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.model.ActivityLog;
import krungthai.gm.rcm.gateway.service.service.ActivityLogService;
import krungthai.gm.rcm.gateway.service.service.UserAccountService;
import krungthai.gm.rcm.gateway.service.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.MDC;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.validation.BindingResult;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;
import java.security.Principal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static krungthai.gm.rcm.gateway.service.common.GMRConstants.GEN_UUID;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class GMActivityLogAOP {

	private final ActivityLogService activityLogService;

	private final UserAccountService userAccountService;

    @Pointcut("@annotation(krungthai.gm.rcm.gateway.service.annotation.GMActivityLog)")
	public void pointcutGMActivityLog() {
	}

	@Around(value = "pointcutGMActivityLog()")
	public Object around(ProceedingJoinPoint point) throws Throwable {
		log.debug("*********** Start GMActivityLog ***********");

		Authentication authentication =
				SecurityContextHolder
						.getContext()
						.getAuthentication();

		Object result = null;

		Object[] args = point.getArgs();
		MethodSignature signature = (MethodSignature) point.getSignature();
		String methodeName = signature.getName();
		Method method = signature.getMethod();

		result = point.proceed(args);

		if (userAccountService.isAdmUser(authentication.getName())) {
			log.debug("*********** END GMActivityLog ***********");
			return result;
		}

		HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes()))
				.getRequest();

		String clientIp = activityLogService.getClientIp(request);
		ObjectMapper mapper = activityLogService.getJacksonObjectMapper();


		List<Object> requestObject = Arrays.stream(args)
				.filter(object -> !(object instanceof Principal))
				.filter(object -> !(object instanceof BindingResult))
				.toList();
		GMActivityLog activityLog = method.getAnnotation(GMActivityLog.class);
		GMSecured roleSecure = method.getAnnotation(GMSecured.class);
		GMSecuredMenu[] menus = roleSecure.menu();
		String menuJoined = Arrays.stream(menus)
				.map(GMSecuredMenu::value)
				.map(Enum::toString)
				.collect(Collectors.joining(", "));

		String authHeader = request.getHeader("Authorization");

		String token = null;
		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			token = authHeader.substring(7);
		}

		activityLogService.saveLogActivityLog(ActivityLog.builder()
				.action(Arrays.stream(activityLog.action())
                        .map(Enum::name)
                        .collect(Collectors.joining(",")))
				.requestId(MDC.get(GEN_UUID))
				.tokenId(JwtUtils.getJti(token))
				.description(methodeName)
				.menu(menuJoined)
				.clientIp(clientIp)
				.jsonRequest(mapper.writeValueAsString(requestObject))
				.jsonResponse(result == null ? null : mapper.writeValueAsString(result))
				.actionBy(authentication.getName())
				.actionDate(LocalDateTime.now())
				.build()
			);

		log.debug("*********** END GMActivityLog ***********");
		return result;
	}


}
