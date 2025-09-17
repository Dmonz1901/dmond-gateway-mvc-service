package krungthai.gm.rcm.gateway.service.remote.stn_manage;


import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "StnManageApi", url = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.uri}", configuration = AuthForwardInterceptor.class)
public interface StnManageApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.stn-manage.search}")
    Object searchStructureNote(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.stn-manage.dropdown-search-symbol-code}")
    Object searchSymbolCode(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.stn-manage.id}")
    Object findById(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.stn-manage.create}")
    Object createStructureNote(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.stn-manage.update}")
    Object updateStructureNote(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.stn-manage.delete}")
    Object deleteStructureNote(@RequestBody Object object);
}
