package krungthai.gm.rcm.gateway.service.remote.admin;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "AdmDropDownApi", url = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.uri}")
public interface AdmDropDownApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.dropdown.role}")
    Object dropdownRole();

}
