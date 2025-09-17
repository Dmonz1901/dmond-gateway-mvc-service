package krungthai.gm.rcm.gateway.service;

import krungthai.gm.rcm.gateway.service.config.AdmUsersProperties;
import krungthai.gm.rcm.gateway.service.config.AuthConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@EnableFeignClients
@EnableWebSecurity
@EnableConfigurationProperties({AuthConfig.class, AdmUsersProperties.class})
@EnableMethodSecurity(jsr250Enabled = true,securedEnabled = true)
@SpringBootApplication
public class GmRcmGatewayServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(GmRcmGatewayServiceApplication.class, args);
	}

}
