package com.example.dashboard.service.auth;

import com.example.dashboard.entity.Role;
import com.example.dashboard.entity.User;
import com.example.dashboard.request.LoginRequest;
import com.example.dashboard.request.SignupRequest;

public interface AuthService {

    String login(LoginRequest req);

    User signup(SignupRequest req);

    String encodePassword(String rawPassword);

    // ✅ Make sure this matches the implementation
    Role.RoleType parseRole(String role);
}
