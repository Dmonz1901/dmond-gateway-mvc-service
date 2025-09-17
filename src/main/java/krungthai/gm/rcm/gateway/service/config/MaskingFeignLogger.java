package krungthai.gm.rcm.gateway.service.config;

import feign.Logger;
import org.springframework.stereotype.Component;

@Component
public class MaskingFeignLogger extends Logger.JavaLogger {
    @Override
    protected void log(String configKey, String format, Object... args) {
        if (args != null && args.length > 0) {
            for (int i = 0; i < args.length; i++) {
                if (args[i] instanceof String) {
                    // แปลง password ใน URL
                    args[i] = ((String) args[i]).replaceAll("(password=)[^&]*", "$1****");
                }
            }
        }
        super.log(configKey, format, args);
    }
}