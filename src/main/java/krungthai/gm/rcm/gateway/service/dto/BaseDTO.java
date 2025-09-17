package krungthai.gm.rcm.gateway.service.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import krungthai.gm.rcm.gateway.service.common.GMRConstants;
import krungthai.gm.rcm.gateway.service.utils.DateTimeUtils;
import lombok.Getter;
import lombok.Setter;
import org.slf4j.MDC;

import static krungthai.gm.rcm.gateway.service.common.GMRConstants.GEN_UUID;

@Getter
@Setter
public class BaseDTO {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private long responseDateTime = DateTimeUtils.getLongDate();

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String status = GMRConstants.SUCCESS;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String responseCode = "200";

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String responseId = MDC.get(GEN_UUID);
}
