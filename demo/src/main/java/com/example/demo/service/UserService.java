package com.example.demo.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.config.JwtUtil;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String registerUser(User user){
        user.setRole("USER");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User saved with encrypted password";
    }

    public String loginUser(String email, String password){
        User user = userRepository.findByEmail(email);

        if (user == null){
            return "user not found";
        }
        if (passwordEncoder.matches(password, user.getPassword())){
            return JwtUtil.generateToken(user.getEmail(),user.getRole());
        }else {
            return "invalid password";
        }
    }
}
