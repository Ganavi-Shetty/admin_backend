package com.servicehub.demo.controller;



import com.servicehub.demo.entity.User;
import com.servicehub.demo.entity.Provider;
import com.servicehub.demo.repository.UserRepository;
import com.servicehub.demo.repository.ProviderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class UserController {

    private final UserRepository userRepository;
    private final ProviderRepository providerRepository;

    public UserController(UserRepository userRepository,
                          ProviderRepository providerRepository) {
        this.userRepository = userRepository;
        this.providerRepository = providerRepository;
    }

    // ✅ GET ALL USERS
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ GET ALL PROVIDERS
    @GetMapping("/providers")
    public List<Provider> getAllProviders() {
        return providerRepository.findAll();
    }
}
