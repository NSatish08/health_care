package com.example.healthcare.service;

import com.example.healthcare.entity.User;
import com.example.healthcare.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User register(String username, String rawPassword, String email) {
        String hashed = passwordEncoder.encode(rawPassword);
        User u = new User(username, hashed, email);
        return userRepository.save(u);
    }

    public boolean authenticate(String username, String rawPassword) {
        Optional<User> o = userRepository.findByUsername(username);
        if (o.isEmpty()) return false;
        return passwordEncoder.matches(rawPassword, o.get().getPassword());
    }
}
