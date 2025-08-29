
package com.example.miniloan.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "loans")
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Double principal;
    private Double interestRate;
    private Integer tenureMonths;
    private Double interestAmount;
    private Double totalAmount;
    private Double emiAmount;
    private Double remainingAmount;

    // getters and setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Long getUserId(){return userId;}
    public void setUserId(Long u){this.userId=u;}
    public Double getPrincipal(){return principal;}
    public void setPrincipal(Double p){this.principal=p;}
    public Double getInterestRate(){return interestRate;}
    public void setInterestRate(Double r){this.interestRate=r;}
    public Integer getTenureMonths(){return tenureMonths;}
    public void setTenureMonths(Integer t){this.tenureMonths=t;}
    public Double getInterestAmount(){return interestAmount;}
    public void setInterestAmount(Double i){this.interestAmount=i;}
    public Double getTotalAmount(){return totalAmount;}
    public void setTotalAmount(Double t){this.totalAmount=t;}
    public Double getEmiAmount(){return emiAmount;}
    public void setEmiAmount(Double e){this.emiAmount=e;}
    public Double getRemainingAmount(){return remainingAmount;}
    public void setRemainingAmount(Double r){this.remainingAmount=r;}
}
