package com.example.dashboard.service.auth;

import com.example.dashboard.config.JwtUtils;
import com.example.dashboard.entity.Role;
import com.example.dashboard.entity.User;
import com.example.dashboard.repository.UserRepository;
import com.example.dashboard.request.LoginRequest;
import com.example.dashboard.request.SignupRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtils jwtUtils;

    /**
     * Authenticate the user and generate a JWT token.
     */
    @Override
    public String login(LoginRequest req) {
        try {
            // Authenticate with Spring Security
            Authentication auth = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
            );

            // Extract user's role (without ROLE_ prefix)
            String role = auth.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .map(r -> r.replace("ROLE_", ""))
                    .findFirst()
                    .orElse("CLIENT");

            // Generate token containing username + role
            return jwtUtils.generateToken(req.getUsername(), role);
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Invalid username or password", e);
        } catch (Exception e) {
            throw new RuntimeException("Authentication failed", e);
        }
    }

    /**
     * Register a new user, assign encoded password and parsed role.
     */
    @Override
    public User signup(SignupRequest req) {
        userRepo.findByUsername(req.getUsername())
                .ifPresent(u -> { throw new RuntimeException("Username already taken"); });

        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setEmail(req.getEmail());
        user.setFullName(req.getFullName());
        user.setRole(parseRole(req.getRole())); // ✅ sets RoleType enum directly

        return userRepo.save(user);
    }

    /**
     * Utility method for password encoding.
     */
    @Override
    public String encodePassword(String rawPassword) {
        return encoder.encode(rawPassword);
    }

    /**
     * Safely convert a role string into RoleType enum.
     * Defaults to CLIENT if the role is invalid or blank.
     */
    @Override
    public Role.RoleType parseRole(String role) {
        if (role == null || role.isBlank()) {
            return Role.RoleType.CLIENT;
        }
        try {
            return Role.RoleType.valueOf(role.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("⚠ Invalid role provided: " + role + " — defaulting to CLIENT");
            return Role.RoleType.CLIENT;
        }
    }
}
