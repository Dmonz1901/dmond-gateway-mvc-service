package krungthai.gm.rcm.gateway.service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ResponseDTO<T> extends BaseDTO {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String topic;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String responseMessage;

    private T data;

    public ResponseDTO(T data) {
        this.data = data;
    }

}
