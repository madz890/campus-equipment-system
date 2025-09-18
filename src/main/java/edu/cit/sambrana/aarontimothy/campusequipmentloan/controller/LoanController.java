package edu.cit.sambrana.aarontimothy.campusequipmentloan.controller;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Loan;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.repository.LoanRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/loans")   // ✅ lowercase & more REST-friendly
public class LoanController {

    private final LoanRepository loanRepository;

    public LoanController(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    // GET all loans
    @GetMapping
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    // GET loan by ID
    @GetMapping("/{id}")
    public ResponseEntity<Loan> getLoanById(@PathVariable Long id) {
        Optional<Loan> loan = loanRepository.findById(id);
        return loan.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST create loan
    @PostMapping
    public ResponseEntity<?> createLoan(@RequestBody Loan loan) {
        // 1. Enforce max 2 active loans per student
        long activeLoans = loanRepository.countByStudent_IdAndStatus(
                loan.getStudent().getId(), "ACTIVE"
        );
        if (activeLoans >= 2) {
            return ResponseEntity.badRequest().body("Student already has 2 active loans.");
        }

        // 2. Set default startDate and dueDate
        loan.setStartDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(7));
        loan.setStatus("ACTIVE");

        // 3. Save and return
        Loan savedLoan = loanRepository.save(loan);
        return ResponseEntity.ok(savedLoan);
    }


    // PUT update loan
    @PutMapping("/{id}")
    public ResponseEntity<Loan> updateLoan(@PathVariable Long id, @RequestBody Loan loanDetails) {
        return loanRepository.findById(id).map(loan -> {
            loan.setEquipment(loanDetails.getEquipment());
            loan.setStudent(loanDetails.getStudent());
            loan.setStartDate(loanDetails.getStartDate());
            loan.setDueDate(loanDetails.getDueDate());
            loan.setReturnDate(loanDetails.getReturnDate());
            loan.setStatus(loanDetails.getStatus());
            return ResponseEntity.ok(loanRepository.save(loan));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE loan
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable Long id) {
        if (loanRepository.existsById(id)) {
            loanRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
