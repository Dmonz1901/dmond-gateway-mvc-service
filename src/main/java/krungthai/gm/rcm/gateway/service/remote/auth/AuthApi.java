package krungthai.gm.rcm.gateway.service.remote.auth;


import krungthai.gm.rcm.gateway.service.controller.auth.vm.OAuth2RefreshTokenRequestVM;
import krungthai.gm.rcm.gateway.service.controller.auth.vm.OAuth2RevokeTokenRequestVM;
import krungthai.gm.rcm.gateway.service.controller.auth.vm.OAuth2TokenRequestVM;
import krungthai.gm.rcm.gateway.service.dto.ResponseCodeDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "AuthApi", url = "${app.remote.endpoints.api.gm-rcm-oauth2-service.uri}")
public interface AuthApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-oauth2-service.paths.auth.login}")
    ResponseEntity<String> login(@RequestParam("username") String username, @RequestParam("password") String password);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-oauth2-service.paths.auth.token}", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    Object getToken(@ModelAttribute OAuth2TokenRequestVM oAuth2TokenRequestVM);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-oauth2-service.paths.auth.token}", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    Object getRefreshToken(@ModelAttribute OAuth2RefreshTokenRequestVM oAuth2RefreshTokenRequestVM);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-oauth2-service.paths.auth.revoke}", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    ResponseEntity<String> revokeToken(@ModelAttribute OAuth2RevokeTokenRequestVM oAuth2RevokeTokenRequestVM);

    @GetMapping(value = "${app.remote.endpoints.api.gm-rcm-oauth2-service.paths.auth.authorize}", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    ResponseCodeDTO authorize(
            @RequestParam("client_id") String clientId,
            @RequestParam("response_type") String responseType,
            @RequestParam("scope") String scope,
            @RequestParam("response_mode") String responseMode,
            @RequestParam("redirect_uri") String redirectUri
    );

}
