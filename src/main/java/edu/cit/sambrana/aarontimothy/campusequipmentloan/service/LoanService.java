package edu.cit.sambrana.aarontimothy.campusequipmentloan.service;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Loan;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LoanService {
    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    public Optional<Loan> getLoanById(Long id) {
        return loanRepository.findById(id);
    }

    public Loan createLoan(Loan loan) {
        // Rule: max 2 active loans per student
        long activeLoans = loanRepository.countByStudent_IdAndStatus(loan.getStudent().getId(), "ACTIVE");
        if (activeLoans >= 2) {
            throw new IllegalStateException("Student already has 2 active loans.");
        }

        // Set defaults
        loan.setStartDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(7));
        loan.setStatus("ACTIVE");

        return loanRepository.save(loan);
    }

    public Loan updateLoan(Long id, Loan loanDetails) {
        return loanRepository.findById(id).map(loan -> {
            loan.setEquipment(loanDetails.getEquipment());
            loan.setStudent(loanDetails.getStudent());
            loan.setStartDate(loanDetails.getStartDate());
            loan.setDueDate(loanDetails.getDueDate());
            loan.setReturnDate(loanDetails.getReturnDate());
            loan.setStatus(loanDetails.getStatus());
            return loanRepository.save(loan);
        }).orElseThrow(() -> new IllegalStateException("Loan not found"));
    }

    public void deleteLoan(Long id) {
        if (!loanRepository.existsById(id)) {
            throw new IllegalStateException("Loan not found");
        }
        loanRepository.deleteById(id);
    }
}
