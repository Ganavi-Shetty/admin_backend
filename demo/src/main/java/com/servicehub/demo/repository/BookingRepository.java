package com.servicehub.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.servicehub.demo.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}