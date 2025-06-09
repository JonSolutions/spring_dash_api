package com.josef.dash_apis.jwtAuth.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.josef.dash_apis.enums.TokenType;
import com.josef.dash_apis.models.CustomerModel;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Token")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TokenModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Who owns this token
    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinColumn(name = "user_id")
    private CustomerModel user;

    // Actual token string (or a hashed version for extra security)
    @Column(nullable = false, unique = true, length = 512)
    private String token;

    @Column(name = "token_type")
    @Enumerated(EnumType.STRING)
    private TokenType tokenType;

    // Is it currently valid or expired/revoked?
    private boolean isRevoked = false;
    private boolean isExpired = false;

    // Device or client session ID
    private String deviceId;

}
