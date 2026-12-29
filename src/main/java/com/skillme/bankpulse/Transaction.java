package com.skillme.bankpulse;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(name="transactions")
public class Transaction {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private BigDecimal amount;
 private String type;
 private LocalDateTime timestamp;
 @ManyToOne private Account account;
 public Transaction(){}
 public Transaction(BigDecimal amount,String type,Account account){this.amount=amount;this.type=type;this.account=account;this.timestamp=LocalDateTime.now();}
 public Long getId(){return id;}
 public BigDecimal getAmount(){return amount;}
 public String getType(){return type;}
 public LocalDateTime getTimestamp(){return timestamp;}
 public Account getAccount(){return account;}
}
