package krungthai.gm.rcm.gateway.service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record AdmUserDTO(
        String username,
        String roleCode
) {

}