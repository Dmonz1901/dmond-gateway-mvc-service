package krungthai.gm.rcm.gateway.service.controller.stn_trans;


import krungthai.gm.rcm.gateway.service.annotation.GMActivityLog;
import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.ActivityLogAction;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.stn_trans.StnTransReportApi;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/stn-trans/report")
public class StnTransReportController {

    private final StnTransReportApi stnTransReportApi;

    private static void logRequest(Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));
    }

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping(value = "/bo-deal-finder",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.BO_DEAL_FINDER)
            }
    )
    public ResponseEntity<Object> getBoDealFinderReport(@RequestBody Object request) {
        logRequest(request);

        var response = stnTransReportApi.getBoDealFinderReport(request);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/fo-deal-finder",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.FO_DEAL_FINDER)
            }
    )
    public ResponseEntity<Object> getFoDealFinderReport(@RequestBody Object request) {
        logRequest(request);

        var response = stnTransReportApi.getFoDealFinderReport(request);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/acct-deal-finder",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.ACCT_DEAL_FINDER)
            }
    )
    public ResponseEntity<Object> getAcctDealFinderReport(@RequestBody Object request) {
        logRequest(request);

        var response = stnTransReportApi.getAcctDealFinderReport(request);

        logResponse(response);
        return response;
    }


    @PostMapping(value = "/stn-trans-cashflow",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.CASHFLOW_AND_INTEREST)
            }
    )
    public ResponseEntity<Object> getStnTransCashFlowReport(@RequestBody Object request) {
        logRequest(request);

        var response = stnTransReportApi.getStnTransCashFlowReport(request);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/stn-trans-mtm",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.STN_TRANS_MTM)
            }
    )
    public ResponseEntity<Object> getStnTransMtmReport(@RequestBody Object request) {
        logRequest(request);

        var response = stnTransReportApi.getStnTransMtmReport(request);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/search-symbol-summary",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    public ResponseEntity<Object> getSearchSymbolSummaryReport(@RequestBody Object request) {
        logRequest(request);

        var response = stnTransReportApi.getSearchSymbolSummaryReport(request);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/get-stn-trans",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    public ResponseEntity<Object> getStnTransReport(@RequestBody Object request) {
        logRequest(request);

        var response = stnTransReportApi.getStnTransReport(request);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/get-stn-trans-view",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    public ResponseEntity<Object> getStnTransViewReport(@RequestBody Object request) {
        logRequest(request);

        var response = stnTransReportApi.getStnTransViewReport(request);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/get-map-deal-reference",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.FO_DEAL_FINDER)
            }
    )
    public ResponseEntity<Object> getMapDealReferenceReport(@RequestBody Object request) {
        logRequest(request);

        var response = stnTransReportApi.getMapDealReferenceReport(request);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/search-split-margin",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.SPLIT_MARGIN_TRANS)
            }
    )
    @GMActivityLog(action = ActivityLogAction.VIEW)
    public Object searchSplitMarginReport(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransReportApi.searchSplitMarginReport(object);

        logResponse(response);
        return response;
    }
}
