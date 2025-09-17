package krungthai.gm.rcm.gateway.service.controller.stn_manage;


import krungthai.gm.rcm.gateway.service.annotation.GMActivityLog;
import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.ActivityLogAction;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.stn_manage.TypeNoteConfigApi;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/type-note-config")
@RequiredArgsConstructor
public class TypeNoteConfigController {

    private final TypeNoteConfigApi typeNoteConfigApi;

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
                    @GMSecuredMenu(Menus.STATIC_TYPE_NOTE)
            }
    )
    public Object searchTypeNote(@RequestBody Object object) {
        logRequest(object);

        Object response = typeNoteConfigApi.searchTypeNote(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/id")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.STATIC_TYPE_NOTE)
            }
    )
    public Object findById(@RequestBody Object object) {
        logRequest(object);

        Object response = typeNoteConfigApi.findById(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/create")
    @GMSecured(
            action = Action.CREATE,
            menu = {
                    @GMSecuredMenu(Menus.STATIC_TYPE_NOTE)
            }
    )
    @GMActivityLog(action = ActivityLogAction.CREATE)
    public Object createTypeNote(@RequestBody Object object) {
        logRequest(object);

        Object response = typeNoteConfigApi.createTypeNote(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/update")
    @GMSecured(
            action = Action.EDIT,
            menu = {
                    @GMSecuredMenu(Menus.STATIC_TYPE_NOTE)
            }
    )
    @GMActivityLog(action = ActivityLogAction.EDIT)
    public Object updateTypeNote(@RequestBody Object object) {
        logRequest(object);

        Object response = typeNoteConfigApi.updateTypeNote(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/delete")
    @GMSecured(
            action = Action.DELETE,
            menu = {
                    @GMSecuredMenu(Menus.STATIC_TYPE_NOTE)
            }
    )
    @GMActivityLog(action = ActivityLogAction.DELETE)
    public Object deleteTypeNote(@RequestBody Object object) {
        logRequest(object);

        Object response = typeNoteConfigApi.deleteTypeNote(object);

        logResponse(response);
        return response;
    }

}
