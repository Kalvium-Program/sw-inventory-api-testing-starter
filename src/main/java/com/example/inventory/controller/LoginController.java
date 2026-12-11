package com.example.inventory.controller;

import com.example.inventory.security.JwtService;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
    private final AuthenticationManager passwords;
    private final JwtService tokens;

    public LoginController(AuthenticationManager passwords, JwtService tokens) {
        this.passwords = passwords;
        this.tokens = tokens;
    }

    @PostMapping("/api/auth/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest request) {
        try {
            var attempt = UsernamePasswordAuthenticationToken.unauthenticated(
                    request.username(), request.password());
            var user = passwords.authenticate(attempt);
            return ResponseEntity.ok().cacheControl(CacheControl.noStore())
                    .body(new TokenResponse(tokens.issue(user)));
        } catch (BadCredentialsException invalid) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    public record LoginRequest(String username, String password) {}
    public record TokenResponse(String token) {}
}
