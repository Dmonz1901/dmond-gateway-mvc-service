package krungthai.gm.rcm.gateway.service.service;

import krungthai.gm.rcm.gateway.service.model.UserAuthLog;
import krungthai.gm.rcm.gateway.service.repository.JdbcUserAuthLogRepository;
import krungthai.gm.rcm.gateway.service.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserAuthLogServiceImpl implements UserAuthLogService {

    private final JdbcUserAuthLogRepository jdbcUserAuthLogRepository;

    @Async
    @Override
    public void saveUserAuthLogIn(String token, String username, String remoteAdd, String remoteHost, String remotePort, String userAgent, String device, String requestId) {
        LocalDateTime now = LocalDateTime.now();
        jdbcUserAuthLogRepository.save(UserAuthLog.builder()
                .tokenId(JwtUtils.getJti(token))
                .userId(username)
                .createdDate(now)
                .remoteAddr(remoteAdd)
                .remoteHost(remoteHost)
                .remotePort(remotePort)
                .clientIp(remoteAdd)
                .userAgent(userAgent)
                .clientDevice(device)
                .loginTime(now)
                .requestId(requestId)
                .build());
    }

    @Override
    public void saveUserAuthLogout(String jti, String remark, String requestId) {
        UserAuthLog userAuth = jdbcUserAuthLogRepository.findByTokenId(jti);
        if (!ObjectUtils.isEmpty(userAuth)) {
            userAuth.setRequestId(requestId);
            userAuth.setLogoutTime(LocalDateTime.now());
            userAuth.setRemark(remark);
            jdbcUserAuthLogRepository.save(userAuth);
        }
    }

}
