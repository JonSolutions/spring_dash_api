package com.josef.dash_apis.jwtAuth.controllers;

import com.josef.dash_apis.jwtAuth.dtos.LoginRequestDTO;
import com.josef.dash_apis.jwtAuth.dtos.LoginResponseDTO;
import com.josef.dash_apis.jwtAuth.services.JwtAuthService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth/")
public class JwtAuthController {
    private final JwtAuthService jwtAuthService;

    @PostMapping("login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO, HttpServletRequest request) {
        return ResponseEntity.ok(jwtAuthService.login(loginRequestDTO, request));
    }

    @PostMapping("logout")
    public ResponseEntity<String> logout() {
        jwtAuthService.logout();
        return ResponseEntity.ok("Logged out successfully!!");
    }
}
