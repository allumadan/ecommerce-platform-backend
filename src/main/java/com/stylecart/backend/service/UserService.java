package com.stylecart.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.stylecart.backend.entity.User;
import com.stylecart.backend.repository.UserRepository;
import com.stylecart.backend.security.JwtUtil;


import com.stylecart.backend.dto.RegisterRequest;
import com.stylecart.backend.entity.User;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public User registerUser(RegisterRequest request) {

        User user = new User();

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        user.setRole("USER");

        return userRepository.save(user);
    }

    public String loginUser(String email, String password) {

        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null) {
            return "User Not Found";
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            return "Invalid Password";
        }

        return JwtUtil.generateToken(user.getEmail(),user.getRole());
    }
}