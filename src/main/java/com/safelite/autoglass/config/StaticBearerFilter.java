package com.safelite.autoglass.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

class StaticBearerFilter implements Filter {
    private final String token;
    StaticBearerFilter(String token) { this.token = "Bearer " + token; }

    @Override public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        HttpServletResponse w = (HttpServletResponse) res;
        String path = r.getRequestURI();
        if (path.startsWith("/api/v1/webhooks/")) { chain.doFilter(req, res); return; }
        String auth = r.getHeader("Authorization");
        if (auth == null || !auth.equals(token)) { w.setStatus(401); return; }
        chain.doFilter(req, res);
    }
}
