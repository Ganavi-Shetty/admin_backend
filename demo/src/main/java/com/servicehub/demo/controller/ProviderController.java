package com.servicehub.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.servicehub.demo.entity.Provider;
import com.servicehub.demo.repository.ProviderRepository;

@RestController
@RequestMapping("/api/services")
@CrossOrigin(origins = "http://localhost:3000")
public class ProviderController {

    private final ProviderRepository repo;

    public ProviderController(ProviderRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Provider> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Provider create(@RequestBody Provider p) {
        return repo.save(p);
    }

    @PutMapping("/{id}")
    public Provider update(@PathVariable Long id, @RequestBody Provider p) {
        p.setId(id);
        return repo.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}