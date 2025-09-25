package edu.cit.sambrana.aarontimothy.campusequipmentloan.service;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Student;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.User;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.repository.StudentRepository;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.repository.UserRepository;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.dto.UserRegistrationRequest; // ✅ import this
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    // simple in-memory token store
    private final Map<String, String> tokenStore = new HashMap<>();

    public AuthService(UserRepository userRepository,
                       StudentRepository studentRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Student register(UserRegistrationRequest request) {
        // Create and save user
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("STUDENT");
        user = userRepository.save(user);

        // Create and save student linked to user
        Student student = new Student();
        student.setStudentNo(request.getStudentNo());
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setUser(user);

        return studentRepository.save(student);
    }

    // Login
    public String login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (passwordEncoder.matches(password, user.getPassword())) {
            String token = UUID.randomUUID().toString(); // generate random token
            tokenStore.put(token, username); // save it
            return token;
        }
        throw new RuntimeException("Invalid password");
    }

    // Validate token
    public boolean validateToken(String token) {
        return tokenStore.containsKey(token);
    }
}
