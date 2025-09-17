package krungthai.gm.rcm.gateway.service.controller.dropdown;


import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.constant.ConstantConfigApi;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/dropdown")
@RequiredArgsConstructor
public class ConstantConfigDropdownController {

    private final ConstantConfigApi constantConfigApi;

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping(value = "/ccy")
//    @GMSecured(
//            action = Action.VIEW,
//            menu = {
//                    @GMSecuredMenu(Menus.STN_SETUP),
//                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
//            }
//    )
    public Object ccy() {
        Object response = constantConfigApi.ccy();

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/marketer-summit")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.MARKETER),
                    @GMSecuredMenu(Menus.STN_TRANS_REDEEM)
            }
    )
    public Object marketerSummit() {
        Object response = constantConfigApi.marketerSummit();

        logResponse(response);
        return response;
    }
}
