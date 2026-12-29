package com.skillme.bankpulse;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
public class Account {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String ownerName;
 private String accountType;
 private BigDecimal balance;
 public Account(){}
 public Account(String ownerName,String accountType,BigDecimal balance){this.ownerName=ownerName;this.accountType=accountType;this.balance=balance;}
 public Long getId(){return id;}
 public String getOwnerName(){return ownerName;}
 public void setOwnerName(String v){ownerName=v;}
 public String getAccountType(){return accountType;}
 public void setAccountType(String v){accountType=v;}
 public BigDecimal getBalance(){return balance;}
 public void setBalance(BigDecimal v){balance=v;}
}
