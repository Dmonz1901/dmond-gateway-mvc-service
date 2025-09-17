package krungthai.gm.rcm.gateway.service.controller.provider;


import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.provider.ProviderApi;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/sync-symbol")
@RequiredArgsConstructor
public class ProviderSyncSymbolController {

    private final ProviderApi providerApi;

    @PostMapping("/manage")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.STN_SETUP)
            }
    )
    public Object syncSymbolManage(@RequestBody Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));

        Object response = providerApi.syncSymbolManage(object);

        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
        return response;
    }
}
