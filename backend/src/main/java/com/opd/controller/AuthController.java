
package com.opd.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Value("${app.demo.username:admin}")
    private String username;

    @Value("${app.demo.password:admin123}")
    private String password;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> credentials) {

        String enteredUsername = credentials.get("username");
        String enteredPassword = credentials.get("password");

        if (username.equals(enteredUsername) && password.equals(enteredPassword)) {
            return Map.of(
                    "success", true,
                    "message", "Login successful",
                    "username", username
            );
        }

        throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid username or password"
        );
    }
}
