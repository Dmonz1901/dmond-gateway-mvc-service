package krungthai.gm.rcm.gateway.service.controller.admin;


import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.admin.ManageMenuApi;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/manage/menu")
@RequiredArgsConstructor
public class ManageMenuController {

    private final ManageMenuApi manageMenuApi;

    @PostMapping(value = "/list")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.ROLE)
            }
    )
    public Object getAllMenu() {
        Object response = manageMenuApi.getAllMenu();
        log.info("Response -> {}"
                , ObjectMapperUtils.writeValueAsString(response));
        return response;
    }

}
