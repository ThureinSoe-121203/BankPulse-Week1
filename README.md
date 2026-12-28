# BankPulse — SkillMe Spring Boot Developer Track

A Java console bank application, built week by week for the SkillMe internship.

## Week 2 — Transaction History & File Storage

- Every deposit and withdrawal is recorded as a `Transaction` object with the
  date/time, type (`DEPOSIT` / `WITHDRAWAL`), amount, and the resulting balance.
- Menu option **5) View transactions** prints an account's full history.
- Accounts and their transaction history are saved to `bankpulse-data.txt`
  after every change and loaded again on startup, so data survives a restart.
- Account numbers keep auto-incrementing correctly after a restart
  (the next number is restored from the highest saved account).

### Data file format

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
| `Account.java` | One account: number, holder, balance, deposit/withdraw rules, transaction list, history printing |
| `Bank.java` | Holds all accounts, opens/finds accounts, saves and loads `bankpulse-data.txt` |
| `Transaction.java` | One deposit/withdrawal: timestamp, type, amount, resulting balance; converts to/from a data-file line |
| `Main.java` | Console menu (Scanner, loop, input validation), saves after every change |

## How to run

```bash
javac Main.java Account.java Bank.java Transaction.java
java Main
```

Run it, open an account, deposit and withdraw, choose **5** to see the
transaction history, then exit and run `java Main` again — the account,
balance, and history are loaded back from `bankpulse-data.txt`.

## Demo

The **Week 2 demo** GitHub Actions workflow compiles the project, runs it
(open account, deposit 1000, withdraw 250, view history), restarts it, and
checks that the account, both transactions, and the 750.00 balance were
loaded from the data file.
