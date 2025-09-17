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
@RequestMapping("/api/app")
@RequiredArgsConstructor
public class AppSystemController {

    private final ConstantConfigApi constantConfigApi;

    @PostMapping(value = "/system")
    public Object getAppSystem() {
        Object response = constantConfigApi.getAppSystem();

        log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
        return response;
    }

}
