package krungthai.gm.rcm.gateway.service.common.enums;

import lombok.Getter;

@Getter
public enum GrantType {
    AUTHORIZATION_CODE("authorization_code"),
    REFRESH_TOKEN("refresh_token");

    private final String value;

    GrantType(String value) {
        this.value = value;
    }

}
