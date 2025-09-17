package krungthai.gm.rcm.gateway.service.remote.constant;


import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ConstantConfigApi", url = "${app.remote.endpoints.api.gm-rcm-constant-config-service.uri}", configuration = AuthForwardInterceptor.class)
public interface ConstantConfigApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.constant.currency}")
    Object getCurrencyAllByActiveFlagTrue();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.dropdown.ccy}")
    Object ccy();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.dropdown.marketer-summit}")
    Object marketerSummit();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.app.system}")
    Object getAppSystem();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.private-constant.load-private-constant-into-redis}")
    Object loadPrivateConstantIntoRedis();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.private-constant.clear-private-constant}")
    Object clearPrivateConstant();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.private-constant.get-private-constant-redis}")
    Object getAllPrivateConstantRedis();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.private-constant.get-private-constant}")
    Object getAllPrivateConstant();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.public-constant.load-public-constant-into-redis}")
    Object loadPublicConstantIntoRedis();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.public-constant.clear-public-constant}")
    Object clearPublicConstant();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.public-constant.get-public-constant}")
    Object getAllPublicConstant();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.public-constant.get-public-constant-redis}")
    Object getAllPublicConstantRedis();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.public-constant.get-public-constant-by-keys}")
    Object getAllPublicConstantByKeys(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.date.load-date-into-redis}")
    Object loadDateIntoRedis();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.date.clear-date}")
    Object clearDate();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.date.get-all-date}")
    Object getAllDate();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.customer.load-customer-detail-into-redis}")
    Object loadCustomerDetailIntoRedis();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.customer.clear-customer-detail}")
    Object clearCustomerDetail();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.customer.cifNo}")
    Object getCustomerDetailByCifNo(@RequestParam String cifNo);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.customer.list}")
    Object getAllCustomerDetail();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.message.load-message-into-redis}")
    Object loadMessageIntoRedis();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.message.clear-message}")
    Object clearMessage();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.message.code}")
    Object getMessageByCode(@RequestParam String code);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.message.list}")
    Object getAllMessage();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.redis.clear-all}")
    Object clearAll();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.redis.clear-me-user}")
    Object clearMeUser();

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-constant-config-service.paths.redis.clear-oauth}")
    Object clearOauth();

}
