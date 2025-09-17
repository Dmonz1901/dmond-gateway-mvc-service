package krungthai.gm.rcm.gateway.service.controller.auth.vm;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OAuth2RevokeTokenRequestVM {
    private String token;
    private String tokenType;
}
