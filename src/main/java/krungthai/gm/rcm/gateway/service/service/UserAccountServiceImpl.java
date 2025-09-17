package krungthai.gm.rcm.gateway.service.service;


import krungthai.gm.rcm.gateway.service.config.AdmUsersProperties;
import krungthai.gm.rcm.gateway.service.dto.AdmUserDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserAccountServiceImpl implements UserAccountService {

    private final AdmUsersProperties admUsersProperties;

    @Override
    public boolean isAdmUser(String username) {
        return getAdmUser(username) != null;
    }

    private AdmUserDTO getAdmUser(String username) {
        return admUsersProperties.getUsers().stream()
                .filter(o -> o.username().equalsIgnoreCase(username))
                .findFirst()
                .orElse(null);
    }


}
