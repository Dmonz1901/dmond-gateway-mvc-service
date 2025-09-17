package krungthai.gm.rcm.gateway.service.config;

import krungthai.gm.rcm.gateway.service.dto.AdmUserDTO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ConfigurationProperties(prefix = "app.adm")
public class AdmUsersProperties {
    private List<AdmUserDTO> users = new ArrayList<>();
}
