package com.Note.demoNoteapp.Service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.Note.demoNoteapp.Entity.User;
import com.Note.demoNoteapp.Repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerUser(String username, String rawPassword) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already taken");
        }

        User user = new User(null, username, rawPassword);
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword)); // Hash password
        return userRepository.save(user);
    }
}
