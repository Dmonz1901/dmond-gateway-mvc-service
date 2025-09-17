package krungthai.gm.rcm.gateway.service.remote.stn_manage;

import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "TradeTypeBySymbolApi", url = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.uri}", configuration = AuthForwardInterceptor.class)
public interface TradeTypeBySymbolApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-manage-service.paths.trade-type-by-symbol.dropdown}")
    Object dropdownTradeTypeBySymbol(@RequestBody Object object);
}
