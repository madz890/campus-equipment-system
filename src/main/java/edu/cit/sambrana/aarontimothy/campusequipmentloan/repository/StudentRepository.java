package edu.cit.sambrana.aarontimothy.campusequipmentloan.repository;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
