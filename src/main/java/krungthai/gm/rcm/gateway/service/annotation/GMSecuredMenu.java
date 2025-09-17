package krungthai.gm.rcm.gateway.service.annotation;


import krungthai.gm.rcm.gateway.service.common.enums.Menus;

import java.lang.annotation.*;


@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface GMSecuredMenu {
	Menus value();
}
