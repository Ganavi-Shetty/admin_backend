package com.servicehub.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.servicehub.demo.entity.Admin;
import com.servicehub.demo.repository.AdminRepository;

@RestController
@RequestMapping("/api/users") // IMPORTANT
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    private final AdminRepository repo;

    public AdminController(AdminRepository repo) {
        this.repo = repo;
    }

    // GET ALL USERS
    @GetMapping
    public List<Admin> getAllUsers() {
        return repo.findAll();
    }

    // ADD USER
    @PostMapping
    public Admin createUser(@RequestBody Admin admin) {
        return repo.save(admin);
    }

    // UPDATE USER
    @PutMapping("/{id}")
    public Admin updateUser(@PathVariable Long id, @RequestBody Admin admin) {
        admin.setId(id);
        return repo.save(admin);
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        repo.deleteById(id);
    }
}