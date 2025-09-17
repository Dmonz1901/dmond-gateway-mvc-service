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
@RequestMapping("/api/stn-trans")
@RequiredArgsConstructor
public class StnTransController {

    private final StnTransApi stnTransApi;

    private static void logRequest(Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));
    }

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping("/search")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.STN_TRANS)
            }
    )
    public Object searchStnTrans(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.searchStnTrans(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/get-stn-trans")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    public Object getStnTrans(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.getStnTrans(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/get-stn-trans-view")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    public Object getStnTransView(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.getStnTransView(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/create-scope")
    @GMSecured(
            action = Action.CREATE,
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT),
                    @GMSecuredMenu(Menus.FO_DEAL_FINDER)
            }
    )
    @GMActivityLog(action = ActivityLogAction.CREATE)
    public Object createScope(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.createScope(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/search-symbol-summary")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    public Object searchSymbolSummit(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.searchSymbolSummit(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/get-map-deal-reference")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.FO_DEAL_FINDER)
            }
    )
    public Object getMapDealReference(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.getMapDealReference(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/set-marketer-markup")
    @GMSecured(
            action = {Action.CREATE, Action.EDIT},
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    @GMActivityLog(action = {ActivityLogAction.CREATE, ActivityLogAction.EDIT})
    public Object setMarketerMarkup(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.setMarketerMarkup(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/marketer-trans-search")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.MARKETER),
                    @GMSecuredMenu(Menus.STN_TRANS_REDEEM),
            }
    )
    public Object searchMarketerTrans(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.searchMarketerTrans(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/setup-trans-marketer")
    @GMSecured(
            action = {Action.CREATE, Action.EDIT},
            menu = {
                    @GMSecuredMenu(Menus.MARKETER)
            }
    )
    @GMActivityLog(action = {ActivityLogAction.CREATE, ActivityLogAction.EDIT})
    public Object setupTransMarketer(@RequestBody Object object) {
        logRequest(object);

        Object response = stnTransApi.setupTransMarketer(object);

        logResponse(response);
        return response;
    }
}
