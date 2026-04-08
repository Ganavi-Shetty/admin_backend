package com.servicehub.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.servicehub.demo.entity.Booking;
import com.servicehub.demo.repository.BookingRepository;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:3000")
public class BookingController {

    private final BookingRepository repo;

    public BookingController(BookingRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Booking> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Booking create(@RequestBody Booking b) {
        return repo.save(b);
    }

    @PutMapping("/{id}")
    public Booking update(@PathVariable Long id, @RequestBody Booking b) {
        b.setId(id);
        return repo.save(b);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}