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
@RequestMapping("/api/stn-trans/deal-summary")
public class StnTransDealSummaryController {

    private final StnTransApi stnTransApi;

    private static void logRequest(Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));
    }

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping("/search-symbol-fo-deal-finder")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.FO_DEAL_FINDER)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object searchSymbolFODealFinder(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.searchSymbolFODealFinder(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/fo-deal-search")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.FO_DEAL_FINDER)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object searchFODealFinder(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.searchFODealFinder(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/bo-deal-search")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.BO_DEAL_FINDER)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object searchBODealFinder(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.searchBODealFinder(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/acct-deal-search")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.ACCT_DEAL_FINDER)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object searchAcctDealFinder(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.searchAcctDealFinder(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/search-symbol-mtm")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.STN_TRANS_MTM)
            }
    )
    public Object searchSymbolMtm(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.searchSymbolMtm(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/get-stn-trans-mtm")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.STN_TRANS_MTM)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object getStnTransMtm(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.getStnTransMtm(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/deal-summary-search")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.CASHFLOW_AND_INTEREST)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object searchDealSummary(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.searchDealSummary(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/get-stn-trans-cashflow")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.CASHFLOW_AND_INTEREST)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object getStnTransCashFlow(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.getStnTransCashFlow(object);

        logResponse(response);
        return response;
    }
}
