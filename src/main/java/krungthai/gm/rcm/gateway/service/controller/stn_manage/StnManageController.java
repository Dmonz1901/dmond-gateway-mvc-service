package krungthai.gm.rcm.gateway.service.controller.stn_manage;


import krungthai.gm.rcm.gateway.service.annotation.GMActivityLog;
import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.ActivityLogAction;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.stn_manage.StnManageApi;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/stn-setup")
@RequiredArgsConstructor
public class StnManageController {

    private final StnManageApi stnManageApi;

    private static void logRequest(Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));
    }

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping("/search")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.STN_SETUP)
            }
    )
    public Object searchStructureNote(@RequestBody Object object) {
        logRequest(object);

        Object response = stnManageApi.searchStructureNote(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/id")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.STN_SETUP),
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    public Object findById(@RequestBody Object object) {
        logRequest(object);

        Object response = stnManageApi.findById(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/create")
    @GMSecured(
            action = Action.CREATE,
            menu = {
                    @GMSecuredMenu(Menus.STN_SETUP)
            }
    )
    @GMActivityLog(action = ActivityLogAction.CREATE)
    public Object createStructureNote(@RequestBody Object object) {
        logRequest(object);

        Object response = stnManageApi.createStructureNote(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/update")
    @GMSecured(
            action = Action.EDIT,
            menu = {
                    @GMSecuredMenu(Menus.STN_SETUP)
            }
    )
    @GMActivityLog(action = ActivityLogAction.EDIT)
    public Object updateStructureNote(@RequestBody Object object) {
        logRequest(object);

        Object response = stnManageApi.updateStructureNote(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/delete")
    @GMSecured(
            action = Action.DELETE,
            menu = {
                    @GMSecuredMenu(Menus.STN_SETUP)
            }
    )
    @GMActivityLog(action = ActivityLogAction.DELETE)
    public Object deleteStructureNote(@RequestBody Object object) {
        logRequest(object);

        Object response = stnManageApi.deleteStructureNote(object);

        logResponse(response);
        return response;
    }
}
