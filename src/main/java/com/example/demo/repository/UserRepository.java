package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.User;  // ✅ This is critical!

public interface UserRepository extends JpaRepository<User, Long> {
    // Custom queries if needed
}