package com.example.loan_application.controller;

import com.example.loan_application.entity.LoanApplication;
import com.example.loan_application.service.LoanApplicationService;
import com.example.loan_application.dto.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanApplicationController{

    private final LoanApplicationService loanApplicationService;

    public LoanApplicationController(
            LoanApplicationService loanApplicationService){
        this.loanApplicationService = loanApplicationService;
    }

    @PostMapping
    public LoanApplication createLoanApplication(
            @RequestBody LoanApplication application,
            @RequestParam double monthlyIncome,
            @RequestParam int age) {
        return loanApplicationService.createLoanApplication(
                application, monthlyIncome, age);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanApplication> getLoanApplicationById(@PathVariable Long id){
        return loanApplicationService.getLoanApplicationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<LoanApplication> getAllLoanApplications() {
        return loanApplicationService.getAllLoanApplications();
    }
    @GetMapping("/users/{userId}")
    public UserResponse getUserDetails(@PathVariable Long userId) {
        return loanApplicationService.getUserDetails(userId);
    }
}