package krungthai.gm.rcm.gateway.service.remote.cbs_customer;


import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "CustomerDetailApi", url = "${app.remote.endpoints.api.gm-rcm-cbs-customer-service.uri}", configuration = AuthForwardInterceptor.class)
public interface CustomerDetailApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-cbs-customer-service.paths.customer-detail.search}")
    Object searchCustomer(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-cbs-customer-service.paths.customer-detail.history}")
    Object searchCustomerHist(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-cbs-customer-service.paths.customer-detail.cifNo}")
    Object findCustomerByCifNo(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-cbs-customer-service.paths.customer-detail.get-customer-cbs}")
    Object findCustomerCbsByCifNo(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-cbs-customer-service.paths.customer-detail.update}")
    Object updateCustomerDetail(@RequestBody Object object);
}
