
package com.example.miniloan.service;

import com.example.miniloan.model.Loan;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoanServiceTest {
    private final LoanService loanService = new LoanService();

    @Test
    void testLoanCalculation() {
        Loan loan = new Loan();
        loan.setPrincipal(12000.0);
        loan.setInterestRate(10.0);
        loan.setTenureMonths(12);

        Loan result = loanService.calculateAndPopulate(loan);

        assertEquals(1200.0, result.getInterestAmount(), 0.01);
        assertEquals(13200.0, result.getTotalAmount(), 0.01);
        assertEquals(1100.0, result.getEmiAmount(), 0.01);
        assertEquals(13200.0, result.getRemainingAmount(), 0.01);
    }
}
