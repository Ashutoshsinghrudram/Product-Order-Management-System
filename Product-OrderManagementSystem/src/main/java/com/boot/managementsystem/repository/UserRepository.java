package com.boot.managementsystem.repository;

import com.boot.managementsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email (optional but useful)
    User findByEmail(String email);

    // Check if email already exists
    boolean existsByEmail(String email);
}
