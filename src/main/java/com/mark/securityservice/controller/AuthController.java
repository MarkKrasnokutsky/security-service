package com.mark.securityservice.controller;

import com.mark.securityservice.controller.api.rest.AuthApi;
import com.mark.securityservice.domain.dto.request.LoginRequest;
import com.mark.securityservice.domain.dto.request.RefreshRequest;
import com.mark.securityservice.domain.dto.response.TokenResponse;
import com.mark.securityservice.service.KeycloakTokenService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController implements AuthApi {

    private final KeycloakTokenService keycloakTokenService;

    @Override
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest request) {
        TokenResponse token = keycloakTokenService.getToken(request.getUsername(), request.getPassword());
        return ResponseEntity.ok(token);
    }

    @Override
    public ResponseEntity<TokenResponse> refresh(@RequestBody RefreshRequest request) {
        TokenResponse token = keycloakTokenService.refreshToken(request.getRefreshToken());
        return ResponseEntity.ok(token);
    }

    @Override
    public ResponseEntity<Void> validate(@RequestHeader("Authorization") String authHeader) {
        // Если токен невалидный — Spring Security вернёт 401 сам
        // Если дошли сюда — токен валидный
        return ResponseEntity.ok().build();
    }
}
