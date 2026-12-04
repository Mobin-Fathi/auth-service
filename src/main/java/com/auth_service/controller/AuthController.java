package com.auth_service.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");

        // اعتبارسنجی فرضی برای ارائه کلاسی
        if ("admin".equals(username) && "123456".equals(password)) {
            return Map.of(
                    "status", "SUCCESS",
                    "message", "Login successful",
                    "token", "jwt-token-scrum-5-authenticated"
            );
        }

        return Map.of(
                "status", "FAILED",
                "message", "Invalid username or password"
        );
    }

    @GetMapping("/status")
    public String healthCheck() {
        return "Auth Service is up and ready for SCRUM-5.";
    }
}
