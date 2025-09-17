package krungthai.gm.rcm.gateway.service.remote.admin;


import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ManageUserApi", url = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.uri}", configuration = AuthForwardInterceptor.class)
public interface ManageUserApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.user.get-id}")
    Object getUser(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.user.get-name}")
    Object getUserByUsername(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.user.get-ldap}")
    Object searchAdByUsername(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.user.get-list}")
    Object getAllUsers();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.user.get-search}")
    Object getSearchUserAccount(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.user.create}")
    Object createUser(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.user.update}")
    Object updateUser(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.user.delete}")
    Object deleteUser(@RequestBody Object object);
}
