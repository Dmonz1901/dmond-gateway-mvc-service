package krungthai.gm.rcm.gateway.service.controller.dropdown;


import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.admin.AdmDropDownApi;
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
public class RoleController {

    private final AdmDropDownApi admDropDownApi;

    @PostMapping(value = "/role")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.USER)
            }
    )
    public Object dropdownRole() {
        Object response = admDropDownApi.dropdownRole();

        log.info("Response {}", ObjectMapperUtils.writeValueAsString(response));
        return response;
    }

}
