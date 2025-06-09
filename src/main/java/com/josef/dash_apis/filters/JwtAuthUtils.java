package com.josef.dash_apis.filters;

import com.josef.dash_apis.enums.TokenType;
import com.josef.dash_apis.jwtAuth.models.TokenModel;
import com.josef.dash_apis.jwtAuth.repositories.TokenRepository;
import com.josef.dash_apis.models.CustomerModel;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;


@Component
public class JwtAuthUtils {

    private final TokenRepository tokenRepository;

    @Value("${jwt.secret}")
    private String SECRET_KEY;

    public JwtAuthUtils(TokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }

    private Key getSignKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public String generateAccessToken(CustomerModel customer) {
        return Jwts.builder()
                .setSubject(customer.getEmail())
                .signWith(getSignKey(), SignatureAlgorithm.HS512)
                .claim("role", customer.getRole())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 15))
                .compact();
    }

    public String generateRefreshToken(CustomerModel customer) {
        return Jwts.builder()
                .setSubject(customer.getEmail())
                .signWith(getSignKey(), SignatureAlgorithm.HS512)
                .claim("role", customer.getRole())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24 * 7))
                .compact();
    }

public boolean saveToken(String token, TokenType type, CustomerModel customer, String deviceId) {
    TokenModel tokenModel = new TokenModel();
    tokenModel.setToken(token);
    tokenModel.setRevoked(false);
    tokenModel.setExpired(false);
    tokenModel.setTokenType(type);
    tokenModel.setUser(customer);
    tokenModel.setDeviceId(deviceId != null ? deviceId : "unknown");
    tokenRepository.save(tokenModel);
    return true;
}


    public boolean isTokenRevoked(String token) {
        TokenModel tokenModel = tokenRepository.findByToken(token);
        return tokenModel != null && tokenModel.isRevoked();
    }

public boolean isTokenValid(String token, CustomerModel customer) {
    try {
        final String username = extractUsername(token);
        return username.equals(customer.getEmail()) && !isTokenRevoked(token) && !isTokenExpired(token);
    } catch (Exception e) {
        return false;
    }
}

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }


public String extractAccessToken(HttpServletRequest request) {
    String bearerToken = request.getHeader("Authorization");
    if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
        return bearerToken.substring(7);
    }
    return null;
}


    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public Date extractExpiration(String token) {
        return extractAllClaims(token).getExpiration();
    }

    public String extractRole(String token) {
        return extractAllClaims(token).get("role").toString();
    }
}
