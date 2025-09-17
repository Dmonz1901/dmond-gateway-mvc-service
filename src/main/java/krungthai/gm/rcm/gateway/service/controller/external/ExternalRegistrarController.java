package krungthai.gm.rcm.gateway.service.controller.external;


import krungthai.gm.rcm.gateway.service.annotation.GMActivityLog;
import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.ActivityLogAction;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.external.ExternalApi;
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
public class ExternalRegistrarController {

    private final ExternalApi externalApi;

    @PostMapping("/savebondredeem")
    @GMSecured(
            action = Action.CREATE,
            menu = {
                    @GMSecuredMenu(Menus.STN_TRANS)
            }
    )
    @GMActivityLog(action = ActivityLogAction.CREATE)
    public Object savebondredeem(@RequestBody Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));

        Object response = externalApi.savebondredeem(object);

        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
        return response;
    }

}
