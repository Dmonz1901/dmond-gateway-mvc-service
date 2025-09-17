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
@RequiredArgsConstructor
@RequestMapping("/api/summary-summit")
public class StnTransSummaryController {

    private final StnTransApi stnTransApi;

    private static void logRequest(Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));
    }

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping(value = "/get-transaction-summary")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object getTransactionSummary(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.getTransactionSummary(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/get-transaction-summary-view")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object getTransactionSummaryView(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.getTransactionSummaryView(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/get-transaction-summary-by-sum-id")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.FO_DEAL_FINDER)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object getTransactionSummaryBySumId(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.getTransactionSummaryBySumId(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/summary/save")
    @GMSecured(
            action = {Action.CREATE, Action.EDIT},
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    @GMActivityLog(action = {ActivityLogAction.CREATE, ActivityLogAction.EDIT})
    public Object saveTransactionSummary(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.saveTransactionSummary(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/summary/send")
    @GMSecured(
            action = {Action.CREATE, Action.EDIT},
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    @GMActivityLog(action = {ActivityLogAction.CREATE, ActivityLogAction.EDIT})
    public Object sendTransactionSummary(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.sendTransactionSummary(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/amend/save")
    @GMSecured(
            action = {Action.EDIT},
            menu = {
                    @GMSecuredMenu(Menus.FO_DEAL_FINDER)
            }
    )
    @GMActivityLog(action = ActivityLogAction.EDIT)
    public Object saveAmend(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.saveAmendTransactionSummary(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/amend/send")
    @GMSecured(
            action = {Action.EDIT},
            menu = {
                    @GMSecuredMenu(Menus.FO_DEAL_FINDER)
            }
    )
    @GMActivityLog(action = ActivityLogAction.EDIT)
    public Object sendAmend(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.sendAmendTransactionSummary(object);

        logResponse(response);
        return response;
    }

}
