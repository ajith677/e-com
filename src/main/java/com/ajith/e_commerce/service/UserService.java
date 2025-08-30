package com.ajith.e_commerce.service;

import com.ajith.e_commerce.model.Users;
import com.ajith.e_commerce.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public void saveUser(@Valid Users user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
         Users users = userRepository.createUser(user);
        log.info ("new user created {}{}",users.getEmail(),users.getPassword());
    }
}
