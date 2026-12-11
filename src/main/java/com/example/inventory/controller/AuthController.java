package com.example.inventory.controller;

import com.example.inventory.dto.RegisterRequest;
import com.example.inventory.model.AppUser;
import com.example.inventory.repository.AppUserRepository;
import com.example.inventory.repository.RoleRepository;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserRepository appUserRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AppUserRepository appUserRepository, RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@Valid @RequestBody RegisterRequest request) {
        if (appUserRepository.existsByUsername(request.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username " + request.username() + " is already taken");
        }
        AppUser user = new AppUser(request.username(), passwordEncoder.encode(request.password()));
        // Every new account starts with the lowest role. Promotion is a separate, deliberate step.
        user.addRole(roleRepository.findByName("STAFF").orElseThrow());
        AppUser saved = appUserRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("id", saved.getId(), "username", saved.getUsername()));
    }
}
