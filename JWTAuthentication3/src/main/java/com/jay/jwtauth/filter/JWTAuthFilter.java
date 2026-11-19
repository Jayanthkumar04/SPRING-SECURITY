package com.jay.jwtauth.filter;
import com.jay.jwtauth.service.AuthService;
import com.jay.jwtauth.util.JWTUtil;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTAuthFilter extends OncePerRequestFilter {

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private AuthService authService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        System.out.println("1. JWT Filter Invoked");
        System.out.println("Request URI: " + request.getRequestURI());

        String authHeader = request.getHeader("Authorization");

        System.out.println("2. Authorization Header: "
                + (authHeader != null ? "Present" : "Missing"));

        String token = null;
        String username = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {

            token = authHeader.substring(7);

            System.out.println("3. Token extracted successfully");

            try {
                username = jwtUtil.extractUsername(token);
                System.out.println("4. Username extracted: " + username);

            } catch (Exception e) {
                System.out.println("JWT extraction failed: " + e.getMessage());
            }
        }

        if (username != null &&
                SecurityContextHolder.getContext().getAuthentication() == null) {

            try {

                UserDetails userDetails =
                        authService.loadUserByUsername(username);

                System.out.println("5. User loaded: "
                        + userDetails.getUsername());

                if (jwtUtil.validateToken(userDetails, username, token)) {

                    System.out.println("6. JWT validation successful");

                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities());

                    authToken.setDetails(
                            new WebAuthenticationDetailsSource()
                                    .buildDetails(request));

                    SecurityContextHolder.getContext()
                            .setAuthentication(authToken);

                    System.out.println("7. Authentication added to SecurityContext");

                } else {
                    System.out.println("6. JWT validation failed");
                }

            } catch (Exception e) {
                System.out.println("Authentication failed: " + e.getMessage());
                SecurityContextHolder.clearContext();
            }
        }

        // Always continue the filter chain
        filterChain.doFilter(request, response);
    }
}
