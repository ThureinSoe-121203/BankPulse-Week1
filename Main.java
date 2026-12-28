import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Console menu.
 * Week 1: Scanner input, while loop, if/else branching, guarding
 * against non-numeric input so the program does not crash.
 * Week 2: saved data is loaded on startup (in Bank), the menu can
 * print an account's full transaction history, and every change
 * is saved to bankpulse-data.txt so it survives a restart.
 */
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank(); // loads saved accounts + history
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== BankPulse (Week 2: history + file storage) ===");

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
                scanner.nextLine();
                continue;
            }
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Holder name: ");
                String name = scanner.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("Name cannot be empty.");
                } else {
                    bank.openAccount(name); // saves to file
                }
            } else if (choice == 2) {
                Account account = askForAccount(bank, scanner);
                if (account != null) {
                    Double amount = askForAmount(scanner, "Deposit amount: ");
                    if (amount != null && account.deposit(amount)) {
                        bank.save();
                        account.printStatement();
                    }
                }
            } else if (choice == 3) {
                Account account = askForAccount(bank, scanner);
                if (account != null) {
                    Double amount = askForAmount(scanner, "Withdraw amount: ");
                    if (amount != null && account.withdraw(amount)) {
                        bank.save();
                        account.printStatement();
                    }
                }
            } else if (choice == 4) {
                bank.listAccounts();
            } else if (choice == 5) {
                Account account = askForAccount(bank, scanner);
                if (account != null) {
                    account.printTransactions();
                }
            } else if (choice == 6) {
                bank.save();
                System.out.println("Saved to " + Bank.DATA_FILE + ". Goodbye!");
                break;
            } else {
                System.out.println("Please choose 1-6.");
            }
        }
        scanner.close();
    }

    private static Account askForAccount(Bank bank, Scanner scanner) {
        System.out.print("Account number: ");
        try {
            int number = scanner.nextInt();
            scanner.nextLine();
            Account account = bank.findAccount(number);
            if (account == null) {
                System.out.println("Account not found.");
            }
            return account;
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number.");
            scanner.nextLine();
            return null;
        }
    }

    private static Double askForAmount(Scanner scanner, String prompt) {
        System.out.print(prompt);
        try {
            double amount = scanner.nextDouble();
            scanner.nextLine();
            return amount;
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number.");
            scanner.nextLine();
            return null;
        }
    }
}
