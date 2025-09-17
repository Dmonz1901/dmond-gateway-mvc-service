package krungthai.gm.rcm.gateway.service.remote.stn_trans;


import krungthai.gm.rcm.gateway.service.config.AuthForwardInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "StnTransApi", url = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.uri}", configuration = AuthForwardInterceptor.class)
public interface StnTransApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.search}")
    Object searchStnTrans(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.get-trans}")
    Object getStnTrans(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.get-trans-view}")
    Object getStnTransView(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.get-map-deal-reference}")
    Object getMapDealReference(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.create-scope}")
    Object createScope(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-transaction-redeem.check-cert-status}")
    Object checkCertStatus(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-transaction-redeem.create}")
    Object createRedeem(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-transaction-redeem.get-recalculate-summary}")
    Object getRecalculateSummary(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-transaction-redeem.search-symbol-summary}")
    Object searchSymbolSummaryRedeem(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.search-symbol-summary}")
    Object searchSymbolSummit(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.deal-summary.search-symbol-fo-deal-finder}")
    Object searchSymbolFODealFinder(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.deal-summary.fo-deal-search}")
    Object searchFODealFinder(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.deal-summary.bo-deal-search}")
    Object searchBODealFinder(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.deal-summary.acct-deal-search}")
    Object searchAcctDealFinder(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.deal-summary.deal-summary-search}")
    Object searchDealSummary(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.summary-summit.get-transaction-summary}")
    Object getTransactionSummary(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.summary-summit.get-transaction-summary-view}")
    Object getTransactionSummaryView(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.summary-summit.get-transaction-summary-by-sum-id}")
    Object getTransactionSummaryBySumId(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.summary-summit.summary-save}")
    Object saveTransactionSummary(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.summary-summit.summary-send}")
    Object sendTransactionSummary(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.summary-summit.amend-save}")
    Object saveAmendTransactionSummary(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.summary-summit.amend-send}")
    Object sendAmendTransactionSummary(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.deal-summary.get-stn-trans-mtm}")
    Object getStnTransMtm(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.deal-summary.search-symbol-mtm}")
    Object searchSymbolMtm(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.deal-summary.get-stn-trans-cashflow}")
    Object getStnTransCashFlow(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.set-marketer-markup}")
    Object setMarketerMarkup(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.marketer-trans-search}")
    Object searchMarketerTrans(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans.setup-trans-marketer}")
    Object setupTransMarketer(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans-marketer.search-marketer-trans-markup}")
    Object searchMarketerTransMarkup(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans-marketer.set-markup}")
    Object setMarketerTransMarkup(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.stn-trans-split-margin.search-split-margin}")
    Object searchSplitMargin(@RequestBody Object object);

}
