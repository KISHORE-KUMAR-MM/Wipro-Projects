package com.example.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.user.entity.*;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}