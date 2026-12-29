# BankPulse — SkillMe Spring Boot Developer Track

A Java console bank application, built week by week for the SkillMe internship.

## Week 2 — Transaction History & File Storage

- Every deposit and withdrawal is recorded as a `Transaction` object with the
  date/time, an enum type (`DEPOSIT` / `WITHDRAWAL`), the amount, and the
  resulting balance.
- `Account.printStatement()` lists the account's full transaction history;
  menu option **5) View transactions** shows it.
- `FileStorage.saveAccounts()` / `FileStorage.loadAccounts()` save all
  accounts and their history to `accounts.txt` after every change and load
  them again on startup, so data survives closing and reopening the program.
- Account numbers keep auto-incrementing correctly after a restart.

### accounts.txt format

One record per line, pipe-separated:

```text
ACCOUNT|1001|Thurein Soe|750.0
TRANSACTION|1001|2026-12-28T21:30:00|DEPOSIT|1000.0|1000.0
TRANSACTION|1001|2026-12-28T21:30:05|WITHDRAWAL|250.0|750.0
```

## Week 1 — Accounts and Transactions in the Console

- Open an account (account numbers auto-start at 1001)
- Deposit money (positive amounts only)
- Withdraw money (rejected if bigger than the balance — never negative)
- List all accounts
- Non-numeric menu input is handled without crashing

## Classes

| File | Role |
| --- | --- |
| `Account.java` | One account: number, holder, balance, deposit/withdraw rules, transaction list, `printStatement()` history |
| `Bank.java` | Holds all accounts, opens/finds accounts, loads and saves via FileStorage |
| `Transaction.java` | One deposit/withdrawal: timestamp, enum type, amount, resulting balance |
| `FileStorage.java` | `saveAccounts()` / `loadAccounts()` for `accounts.txt` (BufferedWriter/BufferedReader) |
| `Main.java` | Console menu (Scanner, loop, input validation), saves after every change |

## How to run

```bash
javac *.java
java Main
```

Run it, open an account, deposit and withdraw, choose **5** to see the
transaction history, then exit and run `java Main` again — the account,
balance, and history are loaded back from `accounts.txt`.

## Demo

The **Week 2 demo** GitHub Actions workflow compiles the project, runs it
(open account, deposit 1000, withdraw 250, view history), restarts it, and
checks that the account, both transactions, and the 750.00 balance were
loaded from `accounts.txt`.

## Week 3 - Spring Boot REST API with H2

See [WEEK3.md](WEEK3.md). Run with `mvn spring-boot:run`; endpoints under `/api/accounts` (GET all, GET by id, POST, PUT, DELETE) with DTO validation and 404 handling, backed by H2 via Spring Data JPA. Demo: the **Week 3 Spring Boot Demo** GitHub Actions workflow.
