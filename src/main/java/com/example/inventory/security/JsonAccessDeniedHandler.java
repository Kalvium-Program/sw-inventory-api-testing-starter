package com.example.inventory.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

public class JsonAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
            AccessDeniedException denied) throws IOException {
        response.setStatus(403);
        response.setContentType("application/problem+json");
        response.getWriter().write(
                "{\"detail\":\"Your role is not allowed to do this.\",\"status\":403,\"title\":\"Forbidden\"}");
    }
}
