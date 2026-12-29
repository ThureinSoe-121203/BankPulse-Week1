package com.skillme.bankpulse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.*;
@RestController
@RequestMapping("/api/accounts")
public class AccountController {
 private final AccountRepository repo;
 public AccountController(AccountRepository repo){this.repo=repo;}
 public record AccountRequest(@NotBlank String ownerName,@NotBlank String accountType,@NotNull @PositiveOrZero BigDecimal balance){}
 public record AccountResponse(Long id,String ownerName,String accountType,BigDecimal balance){
  static AccountResponse from(Account a){return new AccountResponse(a.getId(),a.getOwnerName(),a.getAccountType(),a.getBalance());}
 }
 @GetMapping public List<AccountResponse> getAll(){return repo.findAll().stream().map(AccountResponse::from).toList();}
 @GetMapping("/{id}") public AccountResponse getById(@PathVariable Long id){return repo.findById(id).map(AccountResponse::from).orElseThrow(()->new AccountNotFoundException(id));}
 @PostMapping public ResponseEntity<AccountResponse> create(@Valid @RequestBody AccountRequest r){
  Account saved=repo.save(new Account(r.ownerName(),r.accountType(),r.balance()));
  return ResponseEntity.status(HttpStatus.CREATED).body(AccountResponse.from(saved));}
 @PutMapping("/{id}") public AccountResponse update(@PathVariable Long id,@Valid @RequestBody AccountRequest r){
  Account a=repo.findById(id).orElseThrow(()->new AccountNotFoundException(id));
  a.setOwnerName(r.ownerName());a.setAccountType(r.accountType());a.setBalance(r.balance());
  return AccountResponse.from(repo.save(a));}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){
  if(!repo.existsById(id)) throw new AccountNotFoundException(id);
  repo.deleteById(id);return ResponseEntity.noContent().build();}
 static class AccountNotFoundException extends RuntimeException{AccountNotFoundException(Long id){super("Account not found: "+id);}}
 @ExceptionHandler(AccountNotFoundException.class)
 public ResponseEntity<Map<String,String>> handleNotFound(AccountNotFoundException e){
  return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error",e.getMessage()));}
}
