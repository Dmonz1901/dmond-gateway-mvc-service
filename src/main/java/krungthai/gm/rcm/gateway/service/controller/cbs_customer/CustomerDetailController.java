package krungthai.gm.rcm.gateway.service.controller.cbs_customer;


import krungthai.gm.rcm.gateway.service.annotation.GMActivityLog;
import krungthai.gm.rcm.gateway.service.annotation.GMSecured;
import krungthai.gm.rcm.gateway.service.annotation.GMSecuredMenu;
import krungthai.gm.rcm.gateway.service.common.enums.Action;
import krungthai.gm.rcm.gateway.service.common.enums.ActivityLogAction;
import krungthai.gm.rcm.gateway.service.common.enums.Menus;
import krungthai.gm.rcm.gateway.service.remote.cbs_customer.CustomerDetailApi;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/customer-detail")
@RequiredArgsConstructor
public class CustomerDetailController {

    private final CustomerDetailApi customerDetailApi;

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
                    @GMSecuredMenu(Menus.CUST_DEFINITION)
            }
    )
    public Object searchCustomer(@RequestBody Object object) {
        logRequest(object);

        Object response = customerDetailApi.searchCustomer(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/history")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.CUST_DEFINITION)
            }
    )
    public Object searchCustomerHist(@RequestBody Object object) {
        logRequest(object);

        Object response = customerDetailApi.searchCustomerHist(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/cifNo")
    @GMSecured(
            action = Action.VIEW,
            menu = {
                    @GMSecuredMenu(Menus.CUST_DEFINITION)
            }
    )
    public Object findCustomerByCifNo(@RequestBody Object object) {
        logRequest(object);

        Object response = customerDetailApi.findCustomerByCifNo(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/get-customer-cbs")
    @GMSecured(
            action = Action.EDIT,
            menu = {
                    @GMSecuredMenu(Menus.CUST_DEFINITION)
            }
    )
    @GMActivityLog(action = ActivityLogAction.EDIT)
    public Object getCustomerCbsByCifNo(@RequestBody Object object) {
        logRequest(object);

        Object response = customerDetailApi.findCustomerCbsByCifNo(object);

        logResponse(response);
        return response;
    }

    @PostMapping("/update")
    @GMSecured(
            action = Action.EDIT,
            menu = {
                    @GMSecuredMenu(Menus.CUST_DEFINITION)
            }
    )
    @GMActivityLog(action = ActivityLogAction.EDIT)
    public Object updateCustomerDetail(@RequestBody Object object) {
        logRequest(object);

        Object response = customerDetailApi.updateCustomerDetail(object);

        logResponse(response);
        return response;
    }
}
