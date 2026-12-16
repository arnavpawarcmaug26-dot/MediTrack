package com.meditrack.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.meditrack.dto.SignupRequest;
import com.meditrack.entities.User;
import com.meditrack.entities.UserRole;
import com.meditrack.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void registerUser(SignupRequest request) {

        if (userRepository.existsByUsername(
                request.getUsername())) {

            throw new IllegalArgumentException(
                    "Username already exists");
        }

        if (userRepository.existsByEmail(
                request.getEmail())) {

            throw new IllegalArgumentException(
                    "Email already registered");
        }

        if (userRepository.existsByPhone(
                request.getPhone())) {

            throw new IllegalArgumentException(
                    "Phone number already registered");
        }

        if (!request.getPassword().equals(
                request.getConfirmPassword())) {

            throw new IllegalArgumentException(
                    "Passwords do not match");
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());

        user.setPassword(
                passwordEncoder.encode(request.getPassword()));

        user.setRole(UserRole.ROLE_STAFF);

        userRepository.save(user);
    }
}