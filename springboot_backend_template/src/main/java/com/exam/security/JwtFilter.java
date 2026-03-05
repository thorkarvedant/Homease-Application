package com.exam.security;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.exam.util.JwtUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {//custom filter

    private final JwtUtil jwtUtil; 

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    /**
     * ✅ CHANGE #1
     * Skip JWT filter COMPLETELY for public APIs.
     * This ensures register/login APIs do NOT require Authorization header.
     */
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {

        String path = request.getRequestURI();
        String method = request.getMethod();

        return method.equalsIgnoreCase("OPTIONS")

            // ADMIN
            || path.startsWith("/api/admin/login")

            // VENDOR
            || path.startsWith("/api/vendors/login")
            || path.startsWith("/api/vendors/register")

            // CUSTOMER
            || path.startsWith("/api/customers/login")
            || path.startsWith("/api/customers/register");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        /**
         * ✅ CHANGE #2 (MOST IMPORTANT)
         * If Authorization header is missing,
         * DO NOT block here — let Spring Security decide.
         *
         * This allows:
         *  - public APIs to work
         *  - protected APIs to be blocked by SecurityConfig
         */
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);   // ⬅️ CHANGED
            return;
        }

        String token = authHeader.substring(7);

        /**
         * ✅ CHANGE #3
         * Only reject if token is PRESENT but INVALID.
         */
        if (!jwtUtil.validateToken(token)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid or Expired Token");
            return;
        }

        // ✅ Extract user info from token
        String email = jwtUtil.extractEmail(token);
        String role = jwtUtil.extractRole(token);

        /**
         * ✅ ROLE PREFIX FIX (already correct in your code)
         */
        SimpleGrantedAuthority authority =
                new SimpleGrantedAuthority("ROLE_" + role);

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        email,
                        null,
                        List.of(authority)  //get the list of authorities which that particular role have
                );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        // ✅ Debug log (can remove later)
        System.out.println("AUTH = " +
            SecurityContextHolder.getContext().getAuthentication().getAuthorities());

        filterChain.doFilter(request, response);  //doFilter we used to forward the request
    }
}
