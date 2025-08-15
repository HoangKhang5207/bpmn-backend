package com.project.sep490.security;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final SecurityUtil securityUtil;

    public JwtAuthenticationFilter(SecurityUtil securityUtil) {
        this.securityUtil = securityUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        try {
            String token = extractTokenFromRequest(request);
            
            if (StringUtils.hasText(token) && securityUtil.validateJwtToken(token)) {
                Claims claims = securityUtil.parseJwtToken(token);
                
                // Tạo authentication object
                String userId = claims.getSubject();
                String role = claims.get("role", String.class);
                
                List<SimpleGrantedAuthority> authorities = Collections.emptyList();
                if (role != null && !role.isEmpty()) {
                    authorities = Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role));
                }
                
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    userId, null, authorities);
                
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception e) {
            // Log error nhưng không throw exception để tránh ảnh hưởng đến request
            logger.error("JWT Authentication error: " + e.getMessage());
        }
        
        filterChain.doFilter(request, response);
    }

    private String extractTokenFromRequest(HttpServletRequest request) {
        // Kiểm tra Authorization header
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        
        // Kiểm tra cookie
        String cookieToken = request.getHeader("Cookie");
        if (StringUtils.hasText(cookieToken)) {
            String[] cookies = cookieToken.split(";");
            for (String cookie : cookies) {
                if (cookie.trim().startsWith("JWTToken=")) {
                    return cookie.trim().substring(9);
                }
            }
        }
        
        return null;
    }
} 