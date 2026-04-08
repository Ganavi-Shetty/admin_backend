package com.servicehub.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.servicehub.demo.entity.Provider;

public interface ProviderRepository extends JpaRepository<Provider, Long> {
}