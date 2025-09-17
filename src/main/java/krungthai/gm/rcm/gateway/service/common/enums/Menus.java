package krungthai.gm.rcm.gateway.service.common.enums;

import lombok.Getter;

@Getter
public enum Menus {
    ROLE("role"),
    USER("user"),
    CASHFLOW_AND_INTEREST("cashflow-and-interest"),
    STN_TRANS_MTM("stn-trans-mtm"),
    STN_TRANS("stn-trans"),
    STN_CON_TICKET("stn-con-ticket"),
    STN_TRACK_STATUS("stn-track-status"),
    STATIC_TYPE_NOTE("static-type-note"),
    STATIC_PRODUCT_CONFIG("static-product-config"),
    STN_SETUP("stn-setup"),
    STATIC_GROUP_CONFIG("static-group-config"),
    CUST_DEFINITION("cust-definition"),
    DEAL_SUM_SUMMIT("deal-sum-summit"),
    BO_DEAL_FINDER("bo-deal-finder"),
    ACCT_DEAL_FINDER("acct-deal-finder"),
    FO_DEAL_FINDER("fo-deal-finder"),
    MARKETER("marketer"),
    STN_INFO("stn-info"),
    STN_TRANS_REDEEM("stn-trans-redeem"),
    MARK_UP_TRANS("mark-up-trans"),
    SPLIT_MARGIN_TRANS("split-margin-trans");

    private final String value;

    Menus(String value) {
        this.value = value;
    }
}
