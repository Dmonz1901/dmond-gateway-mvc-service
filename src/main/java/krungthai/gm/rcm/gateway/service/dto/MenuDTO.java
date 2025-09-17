package krungthai.gm.rcm.gateway.service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import krungthai.gm.rcm.gateway.service.common.enums.Action;

import java.util.Set;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record MenuDTO(
		Long menuId,
		String menuCode,
		String menuName,
		String menuPath,
		String menuType,
		String sortIndex,
		Boolean active,
		Long refMenuId,
		Set<Action> actionCode
) {

}
