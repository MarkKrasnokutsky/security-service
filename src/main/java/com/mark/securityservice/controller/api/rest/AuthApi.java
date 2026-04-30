package com.mark.securityservice.controller.api.rest;

import com.mark.securityservice.domain.dto.request.LoginRequest;
import com.mark.securityservice.domain.dto.request.RefreshRequest;
import com.mark.securityservice.domain.dto.response.TokenResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/auth")
public interface AuthApi {

    @PostMapping("/login")
    ResponseEntity<TokenResponse> login(@RequestBody LoginRequest request);

    @PostMapping("/refresh")
    ResponseEntity<TokenResponse> refresh(@RequestBody RefreshRequest request);

    @GetMapping("/validate")
    ResponseEntity<Void> validate(@RequestHeader("Authorization") String authHeader);

}
