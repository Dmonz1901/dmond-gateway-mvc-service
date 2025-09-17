package krungthai.gm.rcm.gateway.service.remote.stn_manage;


import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ProductConfigApi", url = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.uri}", configuration = AuthForwardInterceptor.class)
public interface ProductConfigApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.product-config.dropdown}")
    Object dropdownSubProduct();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.product-config.search}")
    Object searchProduct(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.product-config.id}")
    Object findById(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.product-config.create}")
    Object createProduct(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.product-config.update}")
    Object updateProduct(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.product-config.delete}")
    Object deleteProduct(@RequestBody Object object);
}
