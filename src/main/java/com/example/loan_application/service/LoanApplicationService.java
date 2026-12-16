package com.example.loan_application.service;

import com.example.loan_application.client.UserClient;
import com.example.loan_application.dto.UserResponse;
import com.example.loan_application.entity.LoanApplication;
import com.example.loan_application.repository.LoanApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanApplicationService{

    private final LoanApplicationRepository loanApplicationRepository;
    private final LoanApprovalService loanApprovalService;
    private final UserClient userClient;
    public LoanApplicationService(
            LoanApplicationRepository loanApplicationRepository,
            LoanApprovalService loanApprovalService,
            UserClient userClient) {
        this.loanApplicationRepository = loanApplicationRepository;
        this.loanApprovalService = loanApprovalService;
        this.userClient = userClient;
    }

    public LoanApplication createLoanApplication(LoanApplication application,
                                                 double monthlyIncome,
                                                 int age) {

        boolean eligible = loanApprovalService.isEligible(monthlyIncome, age);

        if (eligible){
            application.setStatus("APPROVED");
        } else{
            application.setStatus("REJECTED");
        }
        return loanApplicationRepository.save(application);
    }

    public Optional<LoanApplication> getLoanApplicationById(Long id){
        return loanApplicationRepository.findById(id);
    }
    public List<LoanApplication> getAllLoanApplications(){
        return loanApplicationRepository.findAll();
    }
    public UserResponse getUserDetails(Long userId){
        return userClient.getUserById(userId);
    }
}