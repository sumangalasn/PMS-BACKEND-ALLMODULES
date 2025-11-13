package com.example.dashboard.config;

import com.example.dashboard.repository.UserRepository;
import com.example.dashboard.config.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http

                .cors(cors -> {})
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                // --- Public Auth Endpoints ---
                                "/api/auth/login",
                                "/api/auth/signup",
                                "/api/auth/**",

                                // --- Employee Module ---
                                "/api/employee/signup/**",
                                "/api/employee/login/**",
                                "/api/employee/employeedashboard/**",
                                "/api/employee/attendance/**",
                                "/api/employee/projects/**",
                                "/api/employee/tasks/**",
                                "/api/employee/tickets/**",
                                "/api/employee/messages/**",
                                "/api/employee/stickynotes/**",
                                "/api/employee/notices/**",

                                // --- Client Module ---
                                "/api/client/dashboard/**",
                                "/api/client/invoices/**",
                                "/api/client/projects/**",
                                "/api/client/tickets/**",
                                "/api/client/estimates/**",
                                "/api/client/issues/**",
                                "/api/client/stickynotes/**",

                                // --- Admin Module ---
                                "/api/admin/projects/**",
                                "/api/admin/clients/**",
                                "/api/admin/sticky-notes/**",
                                "/api/admin/payments/**",
                                "/api/admin/tasks/**",
                                "/api/admin/invoices/**",
                                "/api/admin/estimates/**",
                                "/api/admin/employees/**",
                                "/api/admin/expenses/**",
                                "/api/admin/notices/**",
                                "/api/admin/task-reports/**",
                                "/api/admin/time-logs/**",
                                "/api/admin/events/**",
                                "/api/admin/tickets/**",
                                "/api/admin/email-settings/**",
                                "/api/admin/currencies/**",
                                "/api/admin/theme-settings/**",
                                "/api/admin/time-log-report/**",
                                "/api/admin/ticket-agents/**",
                                "/api/admin/finance/**",
                                "/api/admin/settings/**",
                                "/api/admin/income-expense-report/**",
                                "/api/admin/role-permissions/**",
                                "/api/admin/attendance-settings/**",
                                "/error"
                        ).permitAll() // ✅ These endpoints are public
                        .anyRequest().authenticated() // ✅ Everything else requires login
                )
                // ✅ Handle unauthorized responses gracefully
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((req, res, e) -> {
                            res.setContentType("application/json");
                            res.setStatus(401);
                            res.getWriter().write("{\"error\": \"Unauthorized access\"}");
                        })
                )
                // ✅ Add JWT authentication filter before username/password filter
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // ✅ Password encoder bean
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ✅ Authentication manager bean
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    // ✅ User details service bean (used for authentication)
    @Bean
    public UserDetailsService userDetailsService(UserRepository userRepo) {
        return username -> userRepo.findByUsername(username)
                .map(user -> org.springframework.security.core.userdetails.User
                        .withUsername(user.getUsername())
                        .password(user.getPassword()) // Password must be encoded
                        .roles(String.valueOf(user.getRole()))
                        .build()
                )
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }
}
