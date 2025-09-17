package krungthai.gm.rcm.gateway.service.controller.stn_trans;

import krungthai.gm.rcm.gateway.service.annotation.GMActivityLog;
import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.ActivityLogAction;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.stn_trans.StnTransApi;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/stn-trans-split-margin")
@RequiredArgsConstructor
public class StnTransSplitMarginController {
    private final StnTransApi stnTransApi;

    private static void logRequest(Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));
    }

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping("/search-split-margin")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.SPLIT_MARGIN_TRANS)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object searchSplitMargin(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.searchSplitMargin(object);

        logResponse(response);
        return response;
    }
}
