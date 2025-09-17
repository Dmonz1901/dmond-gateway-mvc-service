package krungthai.gm.rcm.gateway.service.controller.admin;

import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.servlet.http.HttpServletRequest;
import krungthai.gm.rcm.gateway.service.annotation.GMActivityLog;
import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.business.UserAccountBusiness;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.ActivityLogAction;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.dto.ResponseDTO;
import krungthai.gm.rcm.gateway.service.exception.InactiveAccountException;
import krungthai.gm.rcm.gateway.service.redis.model.MeUserAccountModel;
import krungthai.gm.rcm.gateway.service.redis.service.MeUserRedisService;
import krungthai.gm.rcm.gateway.service.remote.admin.ManageUserApi;
import krungthai.gm.rcm.gateway.service.remote.admin.ManageUserMeApi;
import krungthai.gm.rcm.gateway.service.utils.JwtUtils;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/manage/user")
@RequiredArgsConstructor
public class ManageUserController {

    private final ManageUserApi manageUserApi;

    private final UserAccountBusiness userAccountBusiness;

    private static void logRequest(Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));
    }

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping("/me")
    public ResponseDTO<MeUserAccountModel> user(HttpServletRequest request) throws JsonProcessingException {
        String bearer = request.getHeader(HttpHeaders.AUTHORIZATION);
        String username = JwtUtils.getUsername(bearer);

        log.info("Get user me with username {}", username);
        MeUserAccountModel meUserAccountModel = userAccountBusiness.findByUsername(username);

        if(ObjectUtils.isEmpty(meUserAccountModel)){
            throw new InactiveAccountException("your user account is unauthorized");
        }

        logResponse(meUserAccountModel);
        return new ResponseDTO<>(meUserAccountModel);
    }

    @PostMapping(value = "/search")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.USER)
            }
    )
    public Object getSearchUserAccount(@RequestBody Object object) {
        logRequest(object);

        Object response = manageUserApi.getSearchUserAccount(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/id")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.USER)
            }
    )
    public Object getUser(@RequestBody Object object) {
        logRequest(object);

        Object response = manageUserApi.getUser(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/name")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.USER)
            }
    )
    public Object getUserByUsername(@RequestBody Object object) {
        logRequest(object);

        Object response = manageUserApi.getUserByUsername(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/search-ad-user")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.USER)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object searchAdByUsername(@RequestBody Object object) {
        logRequest(object);

        Object response = manageUserApi.searchAdByUsername(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/list")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.USER)
            }
    )
    public Object getAllUsers() {
        Object response = manageUserApi.getAllUsers();

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/create")
    @GMSecured(
            action = Action.CREATE,
            menu = {
                    @GMSecuredMenu(Menus.USER)
            }
    )
    @GMActivityLog(action = ActivityLogAction.CREATE)
    public Object createUser(@RequestBody Object object) {
        logRequest(object);

        Object response = manageUserApi.createUser(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/update")
    @GMSecured(
            action = Action.EDIT,
            menu = {
                    @GMSecuredMenu(Menus.USER)
            }
    )
    @GMActivityLog(action = ActivityLogAction.EDIT)
    public Object updateUser(@RequestBody Object object) {
        logRequest(object);

        Object response = manageUserApi.updateUser(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/delete")
    @GMSecured(
            action = Action.DELETE,
            menu = {
                    @GMSecuredMenu(Menus.USER)
            }
    )
    @GMActivityLog(action = ActivityLogAction.DELETE)
    public Object deleteUser(@RequestBody Object object) {
        logRequest(object);

        Object response = manageUserApi.deleteUser(object);

        logResponse(response);
        return response;
    }

}
