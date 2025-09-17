package krungthai.gm.rcm.gateway.service.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<DoFilter> loggingFilter() {
        // Create and register the filter with Spring Boot
        FilterRegistrationBean<DoFilter> registrationBean = new FilterRegistrationBean<>();

        // Set the custom filter
        registrationBean.setFilter(new DoFilter());

        // Apply the filter to all URL patterns (or specify a subset of URL patterns)
        registrationBean.addUrlPatterns("/*"); // Apply filter to all URLs

        registrationBean.setOrder(Ordered.HIGHEST_PRECEDENCE);

        return registrationBean;

    }
}