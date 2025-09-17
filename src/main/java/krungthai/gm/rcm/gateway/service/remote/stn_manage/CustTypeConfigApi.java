package krungthai.gm.rcm.gateway.service.remote.stn_manage;

import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "CustTypeConfigApi", url = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.uri}", configuration = AuthForwardInterceptor.class)
public interface CustTypeConfigApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.cust-type-config.dropdown}")
    Object dropdownCustType();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.cust-type-config.dropdown-list}")
    Object dropdownCustomerTypeList();
}
