package krungthai.gm.rcm.gateway.service.controller.provider;


import krungthai.gm.rcm.gateway.service.remote.provider.ProviderApi;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/registrar")
@RequiredArgsConstructor
public class ProviderRegistrarController {
    private final ProviderApi providerApi;

    @PostMapping("/redeem_callback")
    public Object redeemCallback(@RequestBody Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));

        Object response = providerApi.redeemCallback(object);

        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
        return response;
    }
}
