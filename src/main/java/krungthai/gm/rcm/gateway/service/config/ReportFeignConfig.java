package krungthai.gm.rcm.gateway.service.config;

import feign.RequestInterceptor;
import feign.codec.Decoder;
import krungthai.gm.rcm.gateway.service.service.UserAccountService;
import krungthai.gm.rcm.gateway.service.utils.DynamicObjectDecoder;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;

@RequiredArgsConstructor
public class ReportFeignConfig{

    private final UserAccountService userAccountService;

    @Bean
    public RequestInterceptor authForwardInterceptor() {
        return new AuthForwardInterceptor(userAccountService);
    }

    @Bean
    public Decoder feignDecoder() {
        return new DynamicObjectDecoder();
    }
}
