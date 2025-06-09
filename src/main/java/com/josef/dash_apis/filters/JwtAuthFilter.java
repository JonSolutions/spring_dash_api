package com.josef.dash_apis.filters;

import com.josef.dash_apis.jwtAuth.models.CustomUserDetails;
import com.josef.dash_apis.jwtAuth.models.TokenModel;
import com.josef.dash_apis.jwtAuth.repositories.TokenRepository;
import com.josef.dash_apis.jwtAuth.services.CustomUserDetailsService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    private final CustomUserDetailsService customUserDetailsService;
    private final TokenRepository tokenRepository;
    private final JwtAuthUtils jwtAuthUtils;

    @Autowired
    public JwtAuthFilter(CustomUserDetailsService customUserDetailsService, TokenRepository tokenRepository, JwtAuthUtils jwtAuthUtils) {
        this.customUserDetailsService = customUserDetailsService;
        this.tokenRepository = tokenRepository;
        this.jwtAuthUtils = jwtAuthUtils;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String path = request.getServletPath();
        return path.startsWith("/api/auth/login") ||
                path.startsWith("/api/v1/customers/add") ||
                path.startsWith("/swagger-ui") ||
                path.startsWith("/v3/api-docs") ||
                path.startsWith("/swagger-resources") ||
                path.startsWith("/swagger-ui.html") ||
                path.startsWith("/webjars");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
    String accessToken = jwtAuthUtils.extractAccessToken(request);
        if (accessToken == null) {
            filterChain.doFilter(request, response);
            return;
        }

        String username = "";
        try{
            username = jwtAuthUtils.extractUsername(accessToken);
        }catch(JwtException e){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid or expired token");
            return;
        }

        TokenModel tokenModel = tokenRepository.findByToken(accessToken);
        if (tokenModel.isExpired() && tokenModel.isRevoked()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Revoked or invalid token");
            return;
        }

        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            CustomUserDetails user = (CustomUserDetails) customUserDetailsService.loadUserByUsername(username);
            System.out.println("CustomUserDetails: " + user);

            if (jwtAuthUtils.isTokenValid(accessToken, user.getCustomer())) {
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());

                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);
    }
}
