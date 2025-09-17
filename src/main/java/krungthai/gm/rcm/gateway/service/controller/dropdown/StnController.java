package krungthai.gm.rcm.gateway.service.controller.dropdown;


import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.stn_manage.*;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/dropdown")
@RequiredArgsConstructor
public class StnController {

    private final StnManageApi stnManageApi;

    private final TypeNoteConfigApi typeNoteConfigApi;

    private final ProductConfigApi productConfigApi;

    private final CustTypeConfigApi custTypeConfigApi;

    private final ProductLevelConfigApi productLevelConfigApi;

    private final MasterStatusConfigApi masterStatusConfigApi;

    private final TradeTypeBySymbolApi tradeTypeBySymbolApi;

    private final SelectOptionConfigApi selectOptionConfigApi;

    private static void logRequest(Object object) {
        log.info("Request {}", ObjectMapperUtils.writeValueAsString(object));
    }

    private static void logResponse(Object object) {
        log.info("Response {}", ObjectMapperUtils.writeValueAsString(object));
    }

    @PostMapping(value = "/type-note")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.STN_SETUP)
            }
    )
    public Object dropdownTypeNote() {
        Object response = typeNoteConfigApi.dropdownTypeNote();

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/sub-product")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.STN_SETUP),
                    @GMSecuredMenu(Menus.STATIC_TYPE_NOTE),
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT)
            }
    )
    public Object dropdownTradeType() {
        Object response = productConfigApi.dropdownSubProduct();

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/cust-type")
    public Object dropdownCustType() {
        Object response = custTypeConfigApi.dropdownCustType();

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/customer-type-list")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.DEAL_SUM_SUMMIT),
                    @GMSecuredMenu(Menus.FO_DEAL_FINDER),
                    @GMSecuredMenu(Menus.STN_TRANS_MTM),
                    @GMSecuredMenu(Menus.CASHFLOW_AND_INTEREST)
            }
    )
    public Object dropdownCustomerTypeList() {
        Object response = custTypeConfigApi.dropdownCustomerTypeList();

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/product-level")
    public Object dropdownProductLevel() {
        Object response = productLevelConfigApi.dropdownProductLevel();

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/master-status")
    public Object dropdownMasterStatus(@RequestBody Object object) {
        logRequest(object);

        Object response = masterStatusConfigApi.dropdownMasterStatus(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/trade-type-by-symbol")
    public Object dropdownTradeTypeBySymbol(@RequestBody Object object) {
        logRequest(object);

        Object response = tradeTypeBySymbolApi.dropdownTradeTypeBySymbol(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/search-symbol-code")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.STN_TRANS),
                    @GMSecuredMenu(Menus.MARK_UP_TRANS),
                    @GMSecuredMenu(Menus.STN_TRANS_MTM),
                    @GMSecuredMenu(Menus.CASHFLOW_AND_INTEREST),
                    @GMSecuredMenu(Menus.STN_TRANS_REDEEM)
            }
    )
    public Object searchSymbolCode(@RequestBody Object object) {
        logRequest(object);

        Object response = stnManageApi.searchSymbolCode(object);

        logResponse(response);
        return response;
    }

    @PostMapping(value = "/get-select-options")
    public Object getSelectOptions(@RequestBody Object object) {
        logRequest(object);

        Object response = selectOptionConfigApi.getSelectOptions(object);

        logResponse(response);
        return response;
    }
}
