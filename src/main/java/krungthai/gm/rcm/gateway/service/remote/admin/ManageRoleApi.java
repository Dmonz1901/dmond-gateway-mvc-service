package krungthai.gm.rcm.gateway.service.remote.admin;


import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ManageRoleApi", url = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.uri}", configuration = AuthForwardInterceptor.class)
public interface ManageRoleApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.role.get-search}")
    Object searchRole(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.role.get-permission-id}")
    Object getRole(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.role.create-permission}")
    Object createRole(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.role.update-permission}")
    Object updateRole(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.role.delete}")
    Object deleteRole(@RequestBody Object object);

}
