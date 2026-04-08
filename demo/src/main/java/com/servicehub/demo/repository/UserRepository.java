package com.servicehub.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.servicehub.demo.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}