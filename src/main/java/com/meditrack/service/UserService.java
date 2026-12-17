package com.meditrack.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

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
    
    public List<User> getAllStaff() {
        return userRepository.findByRole(UserRole.ROLE_STAFF);
    }

    @Transactional
    public void deleteStaff(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        // Only Staff accounts can be deleted
        if (user.getRole() != UserRole.ROLE_STAFF) {
            throw new IllegalArgumentException(
                    "Admin accounts cannot be deleted");
        }

        // Protect existing transaction history
        if (!user.getStockTransactions().isEmpty()) {
            throw new IllegalArgumentException(
                    "Cannot delete staff member with existing transactions");
        }

        userRepository.delete(user);
    }
}