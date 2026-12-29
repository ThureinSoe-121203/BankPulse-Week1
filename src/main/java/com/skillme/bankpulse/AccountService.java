package com.skillme.bankpulse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
@Service
public class AccountService {
 private final AccountRepository accounts;
 private final TransactionRepository transactions;
 public AccountService(AccountRepository accounts,TransactionRepository transactions){this.accounts=accounts;this.transactions=transactions;}
 public Account get(Long id){return accounts.findById(id).orElseThrow(()->new AccountController.AccountNotFoundException(id));}
 private void requirePositive(BigDecimal amount){if(amount==null||amount.signum()<=0)throw new IllegalArgumentException("Amount must be positive");}
 @Transactional public Account deposit(Long id,BigDecimal amount){requirePositive(amount);Account a=get(id);a.setBalance(a.getBalance().add(amount));transactions.save(new Transaction(amount,"DEPOSIT",a));return accounts.save(a);}
 @Transactional public Account withdraw(Long id,BigDecimal amount){requirePositive(amount);Account a=get(id);if(a.getBalance().compareTo(amount)<0)throw new IllegalArgumentException("Insufficient funds");a.setBalance(a.getBalance().subtract(amount));transactions.save(new Transaction(amount,"WITHDRAW",a));return accounts.save(a);}
 @Transactional public Account transfer(Long fromId,Long toId,BigDecimal amount){requirePositive(amount);Account from=get(fromId);Account to=get(toId);if(from.getBalance().compareTo(amount)<0)throw new IllegalArgumentException("Insufficient funds");from.setBalance(from.getBalance().subtract(amount));to.setBalance(to.getBalance().add(amount));transactions.save(new Transaction(amount,"TRANSFER_OUT",from));transactions.save(new Transaction(amount,"TRANSFER_IN",to));accounts.save(to);return accounts.save(from);}
 public List<Transaction> history(Long id){get(id);return transactions.findByAccountId(id);}
}
