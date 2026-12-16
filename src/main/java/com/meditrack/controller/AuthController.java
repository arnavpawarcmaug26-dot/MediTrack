
package com.meditrack.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.meditrack.service.JwtService;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Value("${app.jwt.cookie-secure:false}")
    private boolean secureCookie;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    private ResponseCookie createCookie(String token) {

        return ResponseCookie.from("MEDI_TRACK_TOKEN", token)
                .httpOnly(true)
                .secure(secureCookie)
                .path("/")
                .maxAge(3600)
                .sameSite("Lax")
                .build();
    }

    private String authenticateAndCreateToken(
            String username, String password,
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

    // Thymeleaf login
    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            HttpServletResponse response,
            RedirectAttributes redirectAttributes) {

        try {

            String role = authenticateAndCreateToken(
                    username, password, response);

            if ("ROLE_ADMIN".equals(role)) {
                return "redirect:/admin/dashboard";
            }

            return "redirect:/staff/dashboard";

        } catch (org.springframework.security.core.AuthenticationException ex) {

            redirectAttributes.addFlashAttribute(
                    "error", "Invalid username or password");

            return "redirect:/login?error";
        }
    }

    // JSON login for Postman
    @PostMapping("/api/auth/login")
    @ResponseBody
    public ResponseEntity<?> apiLogin(
            @RequestParam String username,
            @RequestParam String password,
            HttpServletResponse response) {

        try {

            String role = authenticateAndCreateToken(
                    username, password, response);

            return ResponseEntity.ok(Map.of(
                    "message", "Login successful",
                    "role", role));

        } catch (org.springframework.security.core.AuthenticationException ex) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid credentials"));
        }
    }
}
