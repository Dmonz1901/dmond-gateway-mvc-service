package krungthai.gm.rcm.gateway.service.controller.auth.vm;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OAuth2RefreshTokenRequestVM {
    private String grant_type;
    private String refresh_token;
    private String client_id;
    private String client_secret;
}
