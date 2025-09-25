package edu.cit.sambrana.aarontimothy.campusequipmentloan.controller;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.dto.LoginRequest;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.dto.UserRegistrationRequest;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Student;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // ✅ Register a new user + student
    @PostMapping("/register")
    public ResponseEntity<Student> register(@RequestBody UserRegistrationRequest request) {
        Student savedStudent = authService.register(request);
        return ResponseEntity.ok(savedStudent); // 👈 returns created student in body
    }

    // ✅ Login (returns token)
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        String token = authService.login(request.getUsername(), request.getPassword());
        return ResponseEntity.ok(token);
    }
    // 🔹 Token validation endpoint (optional but useful)
    @GetMapping("/validate")
    public ResponseEntity<?> validateToken(@RequestParam String token) {
        boolean valid = authService.validateToken(token);
        if (valid) {
            return ResponseEntity.ok(Map.of("valid", true));
        } else {
            return ResponseEntity.status(401).body(Map.of("valid", false));
        }
    }
}
