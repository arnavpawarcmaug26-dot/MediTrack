package com.meditrack.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;

import com.meditrack.entities.AccountStatus;
import com.meditrack.entities.User;
import com.meditrack.repository.UserRepository;
import com.meditrack.service.JwtService;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.jwt.cookie-secure:false}")
    private boolean secureCookie;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Create JWT authentication cookie
    private ResponseCookie createCookie(String token) {

        return ResponseCookie.from("MEDI_TRACK_TOKEN", token)
                .httpOnly(true)
                .secure(secureCookie)
                .path("/")
                .maxAge(3600)
                .sameSite("Lax")
                .build();
    }

    // Authenticate approved user and generate JWT
    private String authenticateAndCreateToken(
            String username,
            String password,
            HttpServletResponse response) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                username, password));

        UserDetails userDetails =
                (UserDetails) authentication.getPrincipal();

        String token = jwtService.generateToken(userDetails);

        response.addHeader(
                HttpHeaders.SET_COOKIE,
                createCookie(token).toString());

        return userDetails.getAuthorities()
                .iterator().next().getAuthority();
    }

    // Determine the reason for a failed login
    private String getLoginFailureReason(
            String username,
            String password,
            AuthenticationException ex) {

        // Only check account status for disabled accounts
        if (!(ex instanceof DisabledException)) {

            return "error";
        }

        User user = userRepository.findByUsername(username)
                .orElse(null);

        // Do not reveal account status if credentials are invalid
        if (user == null) {

            return "error";
        }

        try {

            if (!passwordEncoder.matches(
                    password, user.getPassword())) {

                return "error";
            }

        } catch (IllegalArgumentException exception) {

            return "error";
        }

        // Password is correct, check approval status
        if (user.getAccountStatus() == AccountStatus.PENDING) {

            return "pending";
        }

        if (user.getAccountStatus() == AccountStatus.REJECTED) {

            return "rejected";
        }

        return "error";
    }

    // Thymeleaf login
    @PostMapping("/login")
    public String login(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpServletResponse response) {

        try {

            String role = authenticateAndCreateToken(
                    username, password, response);

            if ("ROLE_ADMIN".equals(role)) {

                return "redirect:/admin/dashboard";
            }

            return "redirect:/staff/dashboard";

        } catch (AuthenticationException ex) {

            String reason = getLoginFailureReason(
                    username, password, ex);

            return "redirect:/login?" + reason + "=true";
        }
    }

    // JSON login for Postman
    @PostMapping("/api/auth/login")
    @ResponseBody
    public ResponseEntity<?> apiLogin(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpServletResponse response) {

        try {

            String role = authenticateAndCreateToken(
                    username, password, response);

            return ResponseEntity.ok(Map.of(
                    "message", "Login successful",
                    "role", role));

        } catch (AuthenticationException ex) {

            String reason = getLoginFailureReason(
                    username, password, ex);

            if ("pending".equals(reason)) {

                return ResponseEntity
                        .status(HttpStatus.FORBIDDEN)
                        .body(Map.of(
                                "message",
                                "Your account is awaiting administrator approval."
                        ));
            }

            if ("rejected".equals(reason)) {

                return ResponseEntity
                        .status(HttpStatus.FORBIDDEN)
                        .body(Map.of(
                                "message",
                                "Your registration request has been rejected."
                        ));
            }

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "message", "Invalid credentials"
                    ));
        }
    }
}