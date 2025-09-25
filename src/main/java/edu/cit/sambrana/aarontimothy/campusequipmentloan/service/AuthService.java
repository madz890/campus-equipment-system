package edu.cit.sambrana.aarontimothy.campusequipmentloan.service;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Student;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.User;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.repository.StudentRepository;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(StudentRepository studentRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Student register(Student student) {
        // Create a User from Student info
        User user = new User();
        user.setUsername(student.getUser().getUsername());
        user.setEmail(student.getEmail());
        user.setPassword(passwordEncoder.encode(student.getUser().getPassword())); // encode password
        user.setRole("STUDENT");

        // Save user first
        user = userRepository.save(user);

        // Link user to student
        student.setUser(user);

        // Save student
        return studentRepository.save(student);
    }

    public boolean login(String username, String rawPassword) {
        return userRepository.findByUsername(username)
                .map(user -> passwordEncoder.matches(rawPassword, user.getPassword()))
                .orElse(false);
    }
}
