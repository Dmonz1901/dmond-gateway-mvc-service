package krungthai.gm.rcm.gateway.service.remote.admin;


import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "ManageMenuApi", url = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.uri}", configuration = AuthForwardInterceptor.class)
public interface ManageMenuApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.menu.get-list}")
    Object getAllMenu();

}
