package krungthai.gm.rcm.gateway.service.remote.provider;


import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ProviderApi", url = "${app.remote.endpoints.api.gm-rcm-provider-service.uri}", configuration = AuthForwardInterceptor.class)
public interface ProviderApi {
    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-provider-service.paths.sync-symbol.manage}")
    Object syncSymbolManage(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-provider-service.paths.registrar.redeem_callback}")
    Object redeemCallback(@RequestBody Object object);
}
