
package com.example.miniloan.controller;

import com.example.miniloan.model.Loan;
import com.example.miniloan.repository.LoanRepository;
import com.example.miniloan.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3000") // allow frontend requests
@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private LoanService loanService;

    @PostMapping
    public Loan createLoan(@RequestBody Loan loan, HttpServletRequest request){
        // Get userId from JWT claims if not in body
        if(loan.getUserId() == null){
            Object claims = request.getAttribute("claims");
            if(claims != null){
                try {
                    Long userId = ((io.jsonwebtoken.Claims)claims).get("userId", Long.class);
                    loan.setUserId(userId);
                } catch(Exception e){}
            }
        }
        Loan calc = loanService.calculateAndPopulate(loan);
        return loanRepository.save(calc);
    }

    @GetMapping("/summary/{userId}")
    public List<Loan> summary(@PathVariable Long userId, HttpServletRequest request){
        // Optional: check userId in token
        Object claims = request.getAttribute("claims");
        if(claims != null){
            try {
                Long tokenUserId = ((io.jsonwebtoken.Claims)claims).get("userId", Long.class);
                if(!tokenUserId.equals(userId)) throw new RuntimeException("Forbidden");
            } catch(Exception e){
                throw new RuntimeException("Forbidden");
            }
        }
        return loanRepository.findByUserId(userId);
    }
}
