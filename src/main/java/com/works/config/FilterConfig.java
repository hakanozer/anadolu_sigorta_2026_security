package com.works.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.io.IOException;

@Configuration
@Slf4j
public class FilterConfig implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) servletRequest;
        HttpServletResponse res = (HttpServletResponse) servletResponse;

        String url = req.getRequestURI();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = "Anonymous";
        long time = System.currentTimeMillis();
        String agent = req.getHeader("User-Agent");
        String ip = req.getRemoteAddr();
        String sessionId = req.getSession().getId();
        String roles = "";
        if (auth != null) {
            username = auth.getName();
            for(GrantedAuthority authority : auth.getAuthorities()) {
                roles += authority.getAuthority() + " ";
            }
        }
        // log ile info olarak yazdır
        log.info("URL: {}, " +
                "Username: {}, " +
                "Roles: {}, " +
                "Time: {}, " +
                "Agent: {}, " +
                "IP: {}, " +
                "SessionId: {}",
                url, username, roles, time, agent, ip, sessionId);

        filterChain.doFilter(req, res);
    }


}
