package krungthai.gm.rcm.gateway.service.remote.stn_manage;


import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "TypeNoteConfigApi", url = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.uri}", configuration = AuthForwardInterceptor.class)
public interface TypeNoteConfigApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.type-note-config.dropdown}")
    Object dropdownTypeNote();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.type-note-config.search}")
    Object searchTypeNote(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.type-note-config.id}")
    Object findById(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.type-note-config.create}")
    Object createTypeNote(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.type-note-config.update}")
    Object updateTypeNote(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.type-note-config.delete}")
    Object deleteTypeNote(@RequestBody Object object);
}
