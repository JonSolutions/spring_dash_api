package com.josef.dash_apis.jwtAuth.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import org.jetbrains.annotations.NotNull;

@Data
@NoArgsConstructor
public class LoginRequestDTO {
    @NonNull
    @JsonProperty("username")
    private String username;
    @NonNull
    @JsonProperty("password")
    private String password;

    LoginRequestDTO(@NotNull String username, @NotNull String password) {
        this.username = username;
        this.password = password;
    }
}
