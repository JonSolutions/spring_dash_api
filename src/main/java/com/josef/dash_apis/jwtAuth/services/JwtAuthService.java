package com.josef.dash_apis.jwtAuth.services;

import com.josef.dash_apis.enums.TokenType;
import com.josef.dash_apis.filters.JwtAuthUtils;
import com.josef.dash_apis.jwtAuth.dtos.LoginRequestDTO;
import com.josef.dash_apis.jwtAuth.dtos.LoginResponseDTO;
import com.josef.dash_apis.jwtAuth.models.CustomUserDetails;
import com.josef.dash_apis.jwtAuth.models.TokenModel;
import com.josef.dash_apis.jwtAuth.repositories.TokenRepository;
import com.josef.dash_apis.models.CustomerModel;
import com.josef.dash_apis.repositories.CustomerRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JwtAuthService {
    private final AuthenticationManager authenticationManager;
    private final CustomerRepository customerRepository;
    private final TokenRepository tokenRepository;
    private final JwtAuthUtils jwtAuthUtils;

    @Autowired
    public JwtAuthService(AuthenticationManager authenticationManager, CustomerRepository customerRepository, TokenRepository tokenRepository, JwtAuthUtils jwtAuthUtils) {
        this.authenticationManager = authenticationManager;
        this.customerRepository = customerRepository;
        this.tokenRepository = tokenRepository;
        this.jwtAuthUtils = jwtAuthUtils;
    }

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO, HttpServletRequest request) {
        System.out.println("Login request: " + loginRequestDTO);
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword())
        );

        CustomerModel customer = customerRepository.findByEmail(loginRequestDTO.getUsername());

        String deviceId = request.getHeader("Device-Id");
        String accessToken = jwtAuthUtils.generateAccessToken(customer);
        if(jwtAuthUtils.saveToken(accessToken, TokenType.ACCESS_TOKEN, customer, deviceId)) {
            System.out.println("Access token generated and saved successfully");
        }else{
            throw new RuntimeException("Access token could not be generated");
        }

        String refreshToken = jwtAuthUtils.generateRefreshToken(customer);
        if(jwtAuthUtils.saveToken(refreshToken, TokenType.REFRESH_TOKEN, customer, deviceId)){
            System.out.println("Refresh token saved successfully");
        }else{
            throw new RuntimeException("Refresh token could not be generated");
        }

        LoginResponseDTO loginResponseDTO = new LoginResponseDTO();
        loginResponseDTO.setAccessToken(accessToken);
        loginResponseDTO.setRefreshToken(refreshToken);
        return loginResponseDTO;
    }

    public void logout() {
        CustomerModel customer = getCustomer();

        List<TokenModel> validTokens = tokenRepository.findAllValidTokensByUser(customer.getCustomerId());
        if (validTokens.isEmpty()) {
            throw new RuntimeException("No valid tokens found for user");
        }

        validTokens.forEach(token -> {
            token.setRevoked(true);
            token.setExpired(true);
        });

        tokenRepository.saveAll(validTokens);
        System.out.println("✅ Logout successful for: " + customer.getEmail());
    }

    private static CustomerModel getCustomer() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("Authentication: " + authentication);
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("User is not authenticated.");
        }

        Object principal = authentication.getPrincipal();
        System.out.println("Principal: " + principal);
        if (!(principal instanceof CustomUserDetails userDetails)) {
            throw new RuntimeException("Invalid user principal. Expected CustomUserDetails but got: " + principal.getClass().getSimpleName());
        }

        return userDetails.getCustomer();
    }

}
