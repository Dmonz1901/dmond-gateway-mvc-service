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
@RequestMapping("/api/stn-transaction-redeem")
@RequiredArgsConstructor
public class StnTransRedeemController {

    private final StnTransApi stnTransApi;

    private static void logRequest(Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));
    }

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping("/check-cert-status")
    @GMSecured(
            action = {Action.CREATE, Action.EDIT},
            menu = {
                    @GMSecuredMenu(Menus.STN_TRANS_REDEEM)
            }
    )
    @GMActivityLog(action = {ActivityLogAction.CREATE, ActivityLogAction.EDIT})
    public Object checkCertStatus(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.checkCertStatus(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/create")
    @GMSecured(
            action = {Action.CREATE, Action.EDIT},
            menu = {
                    @GMSecuredMenu(Menus.STN_TRANS_REDEEM)
            }
    )
    @GMActivityLog(action = {ActivityLogAction.CREATE, ActivityLogAction.EDIT})
    public Object createRedeem(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.createRedeem(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/get-recalculate-summary")
    @GMSecured(
            action = {Action.CREATE, Action.EDIT},
            menu = {
                    @GMSecuredMenu(Menus.STN_TRANS_REDEEM)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object getRecalculateSummary(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.getRecalculateSummary(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/search-symbol-summary")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.STN_TRANS_REDEEM)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object searchSymbolSummaryRedeem(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.searchSymbolSummaryRedeem(object);

        logResponse(response);
        return response;
    }

}
