import java.util.Scanner;

/**
 * ATM menu and transaction operations. Uses Account to access the balance.
 */
public class ATM {
    private final Account account;
    private final Scanner scanner;

    public ATM(Account account, Scanner scanner) {
        this.account = account;
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("\nWelcome, " + account.getAccountHolder() + "!");
        boolean running = true;

        while (running) {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Check balance");
            System.out.println("2. Deposit money");
            System.out.println("3. Withdraw money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = readInteger();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using the ATM.");
                    break;
                default:
                    System.out.println("Invalid option. Choose a number from 1 to 4.");
            }
        }
    }

    public void checkBalance() {
        System.out.printf("Available balance: ₹%.2f%n", account.getBalance());
    }

    public void deposit() {
        System.out.print("Enter amount to deposit: ₹");
        double amount = readAmount();

        if (account.deposit(amount)) {
            System.out.printf("Deposit successful. New balance: ₹%.2f%n",
                    account.getBalance());
        } else {
            System.out.println("Deposit failed. Amount must be greater than zero.");
        }
    }

    public void withdraw() {
        System.out.print("Enter amount to withdraw: ₹");
        double amount = readAmount();

        if (amount <= 0) {
            System.out.println("Withdrawal failed. Amount must be greater than zero.");
        } else if (amount > account.getBalance()) {
            System.out.println("Insufficient balance. Transaction cancelled.");
        } else if (account.withdraw(amount)) {
            System.out.printf("Please collect your cash. Remaining balance: ₹%.2f%n",
                    account.getBalance());
        } else {
            System.out.println("Unable to complete the withdrawal.");
        }
    }

    private int readInteger() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a whole number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private double readAmount() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid amount. Enter a numeric value: ₹");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}
