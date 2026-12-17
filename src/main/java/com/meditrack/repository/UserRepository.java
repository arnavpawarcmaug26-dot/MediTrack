package com.meditrack.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import com.meditrack.entities.AccountStatus;
import com.meditrack.entities.User;
import com.meditrack.entities.UserRole;

import jakarta.persistence.LockModeType;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(UserRole role);
    Optional<User> findByUsername(String username);
    
    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
    
    List<User> findByRoleAndAccountStatusOrderByIdDesc(
            UserRole role,
            AccountStatus accountStatus
    );

    long countByRoleAndAccountStatus(
            UserRole role,
            AccountStatus accountStatus
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<User> findByIdAndRoleAndAccountStatus(
            Long id,
            UserRole role,
            AccountStatus accountStatus
    );
    
}