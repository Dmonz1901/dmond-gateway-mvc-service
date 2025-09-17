package krungthai.gm.rcm.gateway.service.common.enums;

import lombok.Getter;

@Getter
public enum Action {
    CREATE("create"),
    VIEW("view"),
    EDIT("edit"),
    DELETE("delete");

    private final String value;

    Action(String value) {
        this.value = value;
    }

}
