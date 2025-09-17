package krungthai.gm.rcm.gateway.service.redis.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import krungthai.gm.rcm.gateway.service.dto.MenuDTO;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MeUserAccountModel {

	private String jti;

	private String username;

	private String firstNameEn;

	private String lastNameEn;

	private String firstNameTh;

	private String lastNameTh;

	private String shortName;

	private Long roleId;

	private String roleName;

	private String roleCode;

	private String defaultMenuPath;

	private String email;

	private boolean active;

	private List<String> permissions;

	private List<MenuDTO>  mainMenu;

	private List<MenuDTO>  screenMenu;

}
