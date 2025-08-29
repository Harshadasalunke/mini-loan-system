
package com.example.miniloan.service;

import com.example.miniloan.model.Loan;
import org.springframework.stereotype.Service;

@Service
public class LoanService {
    // simple interest calculation: (P * R * T)/100  where T is years (tenureMonths/12)
    public Loan calculateAndPopulate(Loan loan){
        double P = loan.getPrincipal();
        double R = loan.getInterestRate();
        double T = loan.getTenureMonths() / 12.0;
        double interest = (P * R * T) / 100.0;
        double total = P + interest;
        double emi = total / loan.getTenureMonths();
        loan.setInterestAmount(interest);
        loan.setTotalAmount(total);
        loan.setEmiAmount(emi);
        loan.setRemainingAmount(total);
        return loan;
    }
}
