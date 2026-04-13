package com.example.jettyjerseyhomework.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.lang.NonNull; // Импорт для Spring
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;

@Component
public class ContentFilter implements Filter {
    @Override
    public void doFilter(@NonNull ServletRequest request,
                         @NonNull ServletResponse response,
                         @NonNull FilterChain chain) throws IOException, ServletException {
        if (request instanceof HttpServletRequest httpServletRequest) {
            chain.doFilter(new ContentCachingRequestWrapper(httpServletRequest), response);
        } else {
            chain.doFilter(request, response);
        }
    }
}