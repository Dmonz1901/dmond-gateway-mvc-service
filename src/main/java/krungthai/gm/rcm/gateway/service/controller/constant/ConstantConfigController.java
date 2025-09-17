package krungthai.gm.rcm.gateway.service.controller.constant;


import krungthai.gm.rcm.gateway.service.remote.constant.ConstantConfigApi;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/constant")
@RequiredArgsConstructor
public class ConstantConfigController {

    private final ConstantConfigApi constantConfigApi;

    @PostMapping(value = "/ccy")
    public Object getCurrencyAllByActiveFlagTrue() {
        Object response = constantConfigApi.getCurrencyAllByActiveFlagTrue();

        log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
        return response;
    }

}
