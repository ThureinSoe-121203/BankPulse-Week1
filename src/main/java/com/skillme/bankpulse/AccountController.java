package com.skillme.bankpulse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
@RestController
@RequestMapping({"/accounts","/api/accounts"})
public class AccountController {
 private final AccountRepository repo;
 private final AccountService service;
 public AccountController(AccountRepository repo,AccountService service){this.repo=repo;this.service=service;}
 public record AccountRequest(@NotBlank String ownerName,@NotBlank String accountType,@NotNull @PositiveOrZero BigDecimal balance){}
 public record AccountResponse(Long id,String ownerName,String accountType,BigDecimal balance){
  static AccountResponse from(Account a){return new AccountResponse(a.getId(),a.getOwnerName(),a.getAccountType(),a.getBalance());}}
 public record AmountRequest(@NotNull @Positive BigDecimal amount){}
 public record TransferRequest(@NotNull Long toAccountId,@NotNull @Positive BigDecimal amount){}
 public record TransactionResponse(Long id,BigDecimal amount,String type,LocalDateTime timestamp,Long accountId){
  static TransactionResponse from(Transaction t){return new TransactionResponse(t.getId(),t.getAmount(),t.getType(),t.getTimestamp(),t.getAccount().getId());}}
 @GetMapping public List<AccountResponse> getAll(){return repo.findAll().stream().map(AccountResponse::from).toList();}
 @GetMapping("/{id}") public AccountResponse getById(@PathVariable Long id){return AccountResponse.from(service.get(id));}
 @PostMapping public ResponseEntity<AccountResponse> create(@Valid @RequestBody AccountRequest r){Account saved=repo.save(new Account(r.ownerName(),r.accountType(),r.balance()));return ResponseEntity.status(HttpStatus.CREATED).body(AccountResponse.from(saved));}
 @PutMapping("/{id}") public AccountResponse update(@PathVariable Long id,@Valid @RequestBody AccountRequest r){Account a=service.get(id);a.setOwnerName(r.ownerName());a.setAccountType(r.accountType());a.setBalance(r.balance());return AccountResponse.from(repo.save(a));}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id))throw new AccountNotFoundException(id);repo.deleteById(id);return ResponseEntity.noContent().build();}
 @PostMapping("/{id}/deposit") public AccountResponse deposit(@PathVariable Long id,@Valid @RequestBody AmountRequest r){return AccountResponse.from(service.deposit(id,r.amount()));}
 @PostMapping("/{id}/withdraw") public AccountResponse withdraw(@PathVariable Long id,@Valid @RequestBody AmountRequest r){return AccountResponse.from(service.withdraw(id,r.amount()));}
 @PostMapping("/{id}/transfer") public AccountResponse transfer(@PathVariable Long id,@Valid @RequestBody TransferRequest r){return AccountResponse.from(service.transfer(id,r.toAccountId(),r.amount()));}
 @GetMapping("/{id}/transactions") public List<TransactionResponse> transactions(@PathVariable Long id){return service.history(id).stream().map(TransactionResponse::from).toList();}
 static class AccountNotFoundException extends RuntimeException{AccountNotFoundException(Long id){super("Account not found: "+id);}}
 @ExceptionHandler(AccountNotFoundException.class) public ResponseEntity<Map<String,String>> handleNotFound(AccountNotFoundException e){return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error",e.getMessage()));}
 @ExceptionHandler(IllegalArgumentException.class) public ResponseEntity<Map<String,String>> handleBadRequest(IllegalArgumentException e){return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error",e.getMessage()));}
}
