
package com.example.loan_application.service;

import org.springframework.stereotype.Service;

@Service
public class LoanApprovalService {
    public boolean isEligible(double monthlyIncome, int age){
        if(age<21) {
            return false;
        }
        if(monthlyIncome<25000) {
            return false;
        }
        return true;
    }
}
