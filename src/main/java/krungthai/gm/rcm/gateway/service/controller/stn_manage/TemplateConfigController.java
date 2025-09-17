package krungthai.gm.rcm.gateway.service.controller.stn_manage;


import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.stn_manage.TemplateConfigApi;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/template-config")
@RequiredArgsConstructor
public class TemplateConfigController {

    private final TemplateConfigApi templateConfigApi;

    private static void logRequest(Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));
    }

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping("/get-json-template")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT),
                    @GMSecuredMenu(Menus.FO_DEAL_FINDER)
            }
    )
    public Object getJsonTemplate(@RequestBody Object object) {
        logRequest(object);

        Object response = templateConfigApi.getJsonTemplate(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/get-product-template")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    public Object getProductTemplate(@RequestBody Object object) {
        logRequest(object);

        Object response = templateConfigApi.getProductTemplate(object);

        logResponse(response);
        return response;
    }

}
