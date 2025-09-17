package krungthai.gm.rcm.gateway.service.controller.admin;


import krungthai.gm.rcm.gateway.service.annotation.GMActivityLog;
import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.ActivityLogAction;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.admin.ManageRoleApi;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/manage/role")
@RequiredArgsConstructor
public class ManageRoleController {

    private final ManageRoleApi manageRoleApi;

    private static void logRequest(Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));
    }

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping(value = "/search")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.ROLE)
            }
    )
    public Object searchRole(@RequestBody Object object) {
        logRequest(object);

        Object response = manageRoleApi.searchRole(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/permission/id")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.ROLE),
                    @GMSecuredMenu(Menus.USER)
            }
    )
    public Object getRole(@RequestBody Object object) {
        logRequest(object);

        Object response = manageRoleApi.getRole(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/permission/create")
    @GMSecured(
            action = Action.CREATE,
            menu = {
                    @GMSecuredMenu(Menus.ROLE)
            }
    )
    @GMActivityLog(action = ActivityLogAction.CREATE)
    public Object createRole(@RequestBody Object object) {
        logRequest(object);

        Object response = manageRoleApi.createRole(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/permission/update")
    @GMSecured(
            action = Action.EDIT,
            menu = {
                    @GMSecuredMenu(Menus.ROLE)
            }
    )
    @GMActivityLog(action = ActivityLogAction.EDIT)
    public Object updateRole(@RequestBody Object object) {
        logRequest(object);

        Object response = manageRoleApi.updateRole(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/delete")
    @GMSecured(
            action = Action.DELETE,
            menu = {
                    @GMSecuredMenu(Menus.ROLE)
            }
    )
    @GMActivityLog(action = ActivityLogAction.DELETE)
    public Object deleteRole(@RequestBody Object object) {
        logRequest(object);
        return manageRoleApi.deleteRole(object);
    }

}
