package krungthai.gm.rcm.gateway.service.remote.stn_trans;

import krungthai.gm.rcm.gateway.service.config.ReportFeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "StnTransReportApi"
        , url = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.uri}"
        , configuration = ReportFeignConfig.class)
public interface StnTransReportApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.report.bo-deal-finder}",
    consumes = MediaType.APPLICATION_JSON_VALUE,
    produces = MediaType.ALL_VALUE)
    ResponseEntity<Object> getBoDealFinderReport(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.report.fo-deal-finder}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    ResponseEntity<Object> getFoDealFinderReport(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.report.acct-deal-finder}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    ResponseEntity<Object> getAcctDealFinderReport(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.report.stn-trans-cashflow}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    ResponseEntity<Object> getStnTransCashFlowReport(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.report.stn-trans-mtm}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    ResponseEntity<Object> getStnTransMtmReport(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.report.search-symbol-summary}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    ResponseEntity<Object> getSearchSymbolSummaryReport(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.report.get-stn-trans}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    ResponseEntity<Object> getStnTransReport(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.report.get-stn-trans-view}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    ResponseEntity<Object> getStnTransViewReport(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.report.get-map-deal-reference}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    ResponseEntity<Object> getMapDealReferenceReport(@RequestBody Object object);

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-stn-trans-service.paths.report.search-split-margin}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.ALL_VALUE)
    ResponseEntity<Object> searchSplitMarginReport(@RequestBody Object object);
}
