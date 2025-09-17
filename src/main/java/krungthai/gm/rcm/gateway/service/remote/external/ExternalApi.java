package krungthai.gm.rcm.gateway.service.remote.external;


import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ExternalApi", url = "${app.remote.endpoints.api.gm-rcm-external-service.uri}", configuration = AuthForwardInterceptor.class)
public interface ExternalApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-external-service.paths.registrar.savebondredeem}")
    Object savebondredeem(@RequestBody Object object);
}
