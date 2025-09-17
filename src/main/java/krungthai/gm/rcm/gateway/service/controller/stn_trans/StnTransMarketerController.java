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
@RequestMapping("/api/stn-trans-marketer")
@RequiredArgsConstructor
public class StnTransMarketerController {

    private final StnTransApi stnTransApi;

    private static void logRequest(Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));
    }

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping("/search-marketer-trans-markup")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.MARK_UP_TRANS)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object searchMarketerTransMarkup(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.searchMarketerTransMarkup(object);

        logResponse(response);
        return response;
    }


    @PostMapping("/set-markup")
    @GMSecured(
            action = Action.EDIT,
            menu = {
                    @GMSecuredMenu(Menus.MARK_UP_TRANS)
            }
    )
    @GMActivityLog(action = ActivityLogAction.EDIT)
    public Object searchSymbolSummaryRedeem(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.setMarketerTransMarkup(object);

        logResponse(response);
        return response;
    }

}
