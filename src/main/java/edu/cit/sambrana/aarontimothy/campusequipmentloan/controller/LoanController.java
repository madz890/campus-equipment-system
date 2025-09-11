package edu.cit.sambrana.aarontimothy.campusequipmentloan.controller;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Loan;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.repository.LoanRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanController {
    private final LoanRepository loanRepository;

    public LoanController(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @GetMapping
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    @PostMapping
    public Loan createLoan(@RequestBody Loan loan) {
        return loanRepository.save(loan);
    }
}