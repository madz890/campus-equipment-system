package edu.cit.sambrana.aarontimothy.campusequipmentloan.repository;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {
}