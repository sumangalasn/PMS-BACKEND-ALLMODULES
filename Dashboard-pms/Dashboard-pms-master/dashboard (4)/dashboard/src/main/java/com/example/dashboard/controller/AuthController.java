package com.example.dashboard.controller;

import com.example.dashboard.entity.User;
import com.example.dashboard.repository.UserRepository;
import com.example.dashboard.request.LoginRequest;
import com.example.dashboard.request.SignupRequest;
import com.example.dashboard.response.MessageResponse;
import com.example.dashboard.service.auth.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepo;

    // ---------------- LOGIN ----------------
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        try {
            String token = authService.login(req);

            // ✅ user.getRole() is enum → can call .name() safely
            String role = userRepo.findByUsername(req.getUsername())
                    .map(user -> user.getRole().name())
                    .orElse("CLIENT");

            return ResponseEntity.ok(new AuthResponse(token, role));
        } catch (UsernameNotFoundException | BadCredentialsException e) {
            return ResponseEntity.status(401)
                    .body(new MessageResponse("Invalid username or password"));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body(new MessageResponse("Internal server error"));
        }
    }

    // ---------------- SIGNUP ----------------
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest req) {
        try {
            User user = authService.signup(req);
            return ResponseEntity.ok(
                    new MessageResponse("User registered successfully with role: "
                            + user.getRole().name())
            );
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage()));
        }
    }

    // ---------------- HEALTH CHECKS ----------------
    @GetMapping("/ping/login")
    public ResponseEntity<?> loginPing() {
        return ResponseEntity.ok(new MessageResponse("✅ Login API is reachable"));
    }

    @GetMapping("/ping/signup")
    public ResponseEntity<?> signupPing() {
        return ResponseEntity.ok(new MessageResponse("✅ Signup API is reachable"));
    }

    // ---------------- INNER CLASS ----------------
    public static class AuthResponse {
        private final String token;
        private final String role;

        public AuthResponse(String token, String role) {
            this.token = token;
            this.role = role;
        }

        public String getToken() { return token; }
        public String getRole() { return role; }
    }
}
