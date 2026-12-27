import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Console menu.
 * Week 1 concepts: Scanner input, while loop, if/else branching,
 * guarding against non-numeric input so the program does not crash.
 */
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("=== Bank Menu ===");
            System.out.println("1) Open account");
            System.out.println("2) Deposit");
            System.out.println("3) Withdraw");
            System.out.println("4) List accounts");
            System.out.println("5) View transactions");
            System.out.println("6) Exit");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number.");
                scanner.nextLine(); // clear the bad input
                continue;
            }
            scanner.nextLine(); // clear the newline left by nextInt()

            if (choice == 1) {
                System.out.print("Holder name: ");
                String name = scanner.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("Name must not be empty.");
                } else {
                    bank.openAccount(name);
                }
            } else if (choice == 2 || choice == 3 || choice == 5) {
                Account account = readAccount(bank, scanner);
                if (account == null) {
                    continue;
                }
                if (choice == 5) {
                    account.printTransactions();
                } else {
                    System.out.print("Amount: ");
                    double amount;
                    try {
                        amount = scanner.nextDouble();
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter a number.");
                        scanner.nextLine();
                        continue;
                    }
                    scanner.nextLine();
                    if (choice == 2) {
                        account.deposit(amount);
                    } else {
                        account.withdraw(amount);
                    }
                }
            } else if (choice == 4) {
                bank.listAccounts();
            } else if (choice == 6) {
                System.out.println("Goodbye.");
                break;
            } else {
                System.out.println("Invalid choice. Enter 1-6.");
            }
        }
        scanner.close();
    }

    private static Account readAccount(Bank bank, Scanner scanner) {
        System.out.print("Account number: ");
        int number;
        try {
            number = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number.");
            scanner.nextLine();
            return null;
        }
        scanner.nextLine();
        Account account = bank.findAccount(number);
        if (account == null) {
            System.out.println("Account not found.");
        }
        return account;
    }
}
