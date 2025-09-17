package krungthai.gm.rcm.gateway.service.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

import static krungthai.gm.rcm.gateway.service.common.GMRConstants.GEN_UUID;


@Order(Ordered.HIGHEST_PRECEDENCE)
public class DoFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String uuid = UUID.randomUUID().toString();
        MDC.put(GEN_UUID, uuid);
        request.setAttribute(GEN_UUID, uuid);
        try {
            filterChain.doFilter(request, response);
        } finally {
            MDC.remove(GEN_UUID);
        }
    }

}