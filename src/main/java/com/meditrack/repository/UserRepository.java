package com.meditrack.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.meditrack.entities.User;
import com.meditrack.entities.UserRole;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(UserRole role);

}