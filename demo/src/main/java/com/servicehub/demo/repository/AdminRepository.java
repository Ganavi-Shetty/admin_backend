package com.servicehub.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.servicehub.demo.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long> {
}