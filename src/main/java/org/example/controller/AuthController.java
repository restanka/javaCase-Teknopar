package org.example.controller;

import org.example.entity.User;
import org.example.security.JwtUtil;
import org.example.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "1. Authentication", description = "Kullanıcı giriş ve kayıt işlemleri")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserService userService;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtUtil jwtUtil,
                          UserService userService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }

    @Operation(summary = "Kullanıcı girişi", description = "JWT token almak için giriş yapın")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Başarılı giriş"),
            @ApiResponse(responseCode = "401", description = "Geçersiz kimlik bilgileri"),
            @ApiResponse(responseCode = "400", description = "Geçersiz istek formatı")
    })
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@Valid @RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtil.generateToken(authentication);

        Map<String, Object> response = new HashMap<>();
        response.put("token", jwt);
        response.put("type", "Bearer");
        response.put("username", loginRequest.getUsername());
        response.put("message", "Giriş başarılı");

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Kullanıcı kaydı", description = "Yeni kullanıcı oluşturun")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Kullanıcı başarıyla oluşturuldu"),
            @ApiResponse(responseCode = "409", description = "Kullanıcı adı veya email zaten kullanımda"),
            @ApiResponse(responseCode = "400", description = "Geçersiz istek formatı")
    })
    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@Valid @RequestBody RegisterRequest registerRequest) {
        User user = userService.createUser(registerRequest);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Kullanıcı başarıyla oluşturuldu");
        response.put("username", user.getUsername());

        return ResponseEntity.ok(response);
    }

    // Request DTO'ları (aynı kalacak)
    public static class LoginRequest {
        private String username;
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    public static class RegisterRequest {
        private String username;
        private String password;
        private String email;
        private String role = "USER";

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }
}