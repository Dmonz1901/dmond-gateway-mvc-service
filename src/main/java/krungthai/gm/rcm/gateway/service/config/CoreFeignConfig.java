package krungthai.gm.rcm.gateway.service.config;

import feign.Client;
import feign.Logger;
import feign.Retryer;
import feign.codec.Encoder;
import feign.form.spring.SpringFormEncoder;
import krungthai.gm.rcm.gateway.service.component.FeignErrorRetryer;
import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.ssl.SSLContexts;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.boot.autoconfigure.http.HttpMessageConverters;
import org.springframework.cloud.openfeign.support.SpringEncoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

@Configuration
public class CoreFeignConfig {

    private final ObjectFactory<HttpMessageConverters> messageConverters;

    @Autowired
    public CoreFeignConfig(ObjectFactory<HttpMessageConverters> messageConverters) {
        this.messageConverters = messageConverters;
    }

    @Bean
    @Primary
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    Encoder feignFormEncoder() {
        return new SpringFormEncoder(new SpringEncoder(this.messageConverters));
    }


    @Bean
    public Client feignClient() throws ErrorException {
        return new Client.Default(getSSLSocketFactory(), new NoopHostnameVerifier());
    }

    @Bean
    @Primary
    public Logger feignLogger() {
        return new MaskingFeignLogger();
    }

    private SSLSocketFactory getSSLSocketFactory() throws ErrorException {
        try {
            TrustStrategy acceptingTrustStrategy = (cert, authType) -> true;
            SSLContext sslContext = SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
            return sslContext.getSocketFactory();
        } catch (Exception ex) {
            throw new ErrorException(ex.getMessage());
        }
    }

    @Bean
    public Retryer retryer() {
        return new FeignErrorRetryer();
    }

}
