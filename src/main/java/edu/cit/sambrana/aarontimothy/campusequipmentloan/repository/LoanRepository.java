package edu.cit.sambrana.aarontimothy.campusequipmentloan.repository;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    long countByStudent_IdAndStatus(Long studentId, String status);
    List<Loan> findByStudent_Id(Long studentId);
}
