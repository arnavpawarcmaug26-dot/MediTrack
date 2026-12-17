package com.meditrack.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.meditrack.dto.SignupRequest;
import com.meditrack.entities.AccountStatus;
import com.meditrack.entities.User;
import com.meditrack.entities.UserRole;
import com.meditrack.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Register new staff account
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

        // Encrypt password before saving
        user.setPassword(
                passwordEncoder.encode(request.getPassword()));

        // All public registrations are STAFF
        user.setRole(UserRole.ROLE_STAFF);

        // New accounts require admin approval
        user.setAccountStatus(AccountStatus.PENDING);

        userRepository.save(user);
    }

    // Retrieve all staff members
    @Transactional(readOnly = true)
    public List<User> getAllStaff() {

        return userRepository.findByRole(
                UserRole.ROLE_STAFF);
    }

    // Delete staff member
    @Transactional
    public void deleteStaff(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "User not found"));

        // Only staff accounts can be deleted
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

    // Retrieve staff accounts by approval status
    @Transactional(readOnly = true)
    public List<User> getStaffRequests(AccountStatus status) {

        return userRepository
                .findByRoleAndAccountStatusOrderByIdDesc(
                        UserRole.ROLE_STAFF,
                        status
                );
    }

    // Count staff accounts by approval status
    @Transactional(readOnly = true)
    public long countStaffRequests(AccountStatus status) {

        return userRepository.countByRoleAndAccountStatus(
                UserRole.ROLE_STAFF,
                status
        );
    }

    // Approve a pending staff account
    @Transactional
    public void approveUser(Long id) {

        updatePendingStaffStatus(
                id,
                AccountStatus.APPROVED
        );
    }

    // Reject a pending staff account
    @Transactional
    public void rejectUser(Long id) {

        updatePendingStaffStatus(
                id,
                AccountStatus.REJECTED
        );
    }

    // Common method for updating account status
    private void updatePendingStaffStatus(
            Long id,
            AccountStatus newStatus) {

        User user = userRepository
                .findByIdAndRoleAndAccountStatus(
                        id,
                        UserRole.ROLE_STAFF,
                        AccountStatus.PENDING
                )
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Pending staff request not found "
                                + "or already processed."
                        ));

        user.setAccountStatus(newStatus);

        userRepository.save(user);
    }
}