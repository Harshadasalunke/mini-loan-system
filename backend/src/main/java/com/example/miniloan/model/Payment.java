
package com.example.miniloan.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long loanId;
    private Date paymentDate;
    private Double amount;

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Long getLoanId(){return loanId;}
    public void setLoanId(Long l){this.loanId=l;}
    public Date getPaymentDate(){return paymentDate;}
    public void setPaymentDate(Date d){this.paymentDate=d;}
    public Double getAmount(){return amount;}
    public void setAmount(Double a){this.amount=a;}
}
