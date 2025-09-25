package edu.cit.sambrana.aarontimothy.campusequipmentloan.service;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Student;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // 🔹 Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // 🔹 Get student by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
}
