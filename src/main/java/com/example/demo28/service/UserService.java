package com.example.demo28.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.demo28.model.User;
import com.example.demo28.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // acum e corect importat

    // verifică dacă există username
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    // înregistrează un user nou (cu hash)
    public void register(String username, String password) {
        if (existsByUsername(username)) {
            throw new RuntimeException("Username already exists");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password)); // hash-uit
        userRepository.save(user);
    }

    // găsește user după username
    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
}
