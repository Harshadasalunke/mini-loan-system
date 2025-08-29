
package com.example.miniloan.controller;

import com.example.miniloan.model.Payment;
import com.example.miniloan.model.Loan;
import com.example.miniloan.repository.PaymentRepository;
import com.example.miniloan.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private LoanRepository loanRepository;

    @PostMapping("/{loanId}")
    public ResponseEntity<?> pay(@PathVariable Long loanId, @RequestBody Payment payment, HttpServletRequest request){
        Optional<Loan> ol = loanRepository.findById(loanId);
        if(!ol.isPresent()) return ResponseEntity.badRequest().body("Loan not found");
        Loan loan = ol.get();

        // If token present, ensure token userId matches loan.userId
        Object claims = request.getAttribute("claims");
        if(claims != null){
            try {
                Long tokenUserId = ((io.jsonwebtoken.Claims)claims).get("userId", Long.class);
                if(!tokenUserId.equals(loan.getUserId())) return ResponseEntity.status(403).body("FORBIDDEN");
            } catch(Exception e){}
        }

        double rem = loan.getRemainingAmount() - payment.getAmount();
        loan.setRemainingAmount(rem);
        loanRepository.save(loan);

        payment.setLoanId(loanId);
        payment.setPaymentDate(new Date());
        return ResponseEntity.ok(paymentRepository.save(payment));
    }
}
