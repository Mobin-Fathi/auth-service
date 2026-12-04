package com.auth_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");

        // Validate credentials for SCRUM-5 demo
        if ("admin".equals(username) && "123456".equals(password)) {
            return ResponseEntity.ok(Map.of(
                    "status", "SUCCESS",
                    "message", "Login successful",
                    "token", "demo-jwt-token-scrum-5"
            ));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                "status", "FAILED",
                "message", "Invalid credentials"
        ));
    }

    @GetMapping("/status")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Auth Service is running. SCRUM-5 verified.");
    }
}
