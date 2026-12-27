# SkillMe Week 1 — Accounts and Transactions in the Console

A Java console bank application built for the SkillMe Spring Boot Developer
Track, Week 1.

## Features
- Open an account (account numbers auto-start at 1001)
- Deposit money (positive amounts only)
- Withdraw money (rejected if the amount is bigger than the balance —
  the balance can never go negative)
- List all accounts
- View the transaction history of one account
- Non-numeric menu input is handled without crashing

## Classes
| File | Role |
|---|---|
| `src/Account.java` | One account: number, holder, balance, deposit/withdraw rules, transaction history |
| `src/Bank.java` | Holds the list of accounts, opens accounts, finds an account by number |
| `src/Main.java` | Console menu with `Scanner` input |

## How to run
```bash
javac src/*.java
java -cp src Main
```

## Sample session
```text
=== Bank Menu ===
1) Open account
2) Deposit
3) Withdraw
4) List accounts
5) View transactions
6) Exit
Choose: 1
Holder name: Thurein Soe
Account opened: 1001 | Thurein Soe | 0.00

Choose: 2
Account number: 1001
Amount: 500
Deposited 500.00. New balance: 500.00

Choose: 3
Account number: 1001
Amount: 999
Insufficient balance. Withdrawal rejected.

Choose: 5
Account number: 1001
Transactions for account 1001 (Thurein Soe):
  Account opened. Balance: 0.00
  Deposit  +500.00  Balance: 500.00
```

## What I learned
- Encapsulation: `private` fields, access through getters
- Validation before changing state (positive amount, sufficient balance)
- `ArrayList` for accounts and transaction history
- `Scanner` input and handling `InputMismatchException`
