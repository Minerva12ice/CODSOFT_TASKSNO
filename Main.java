import java.util.Scanner;

/**
 * Entry point for the ATM Interface application.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Sample account data for demonstration only.
        Account account = new Account("Student", 5000.00);
        ATM atm = new ATM(account, scanner);

        System.out.println("=================================");
        System.out.println("          JAVA ATM SYSTEM");
        System.out.println("=================================");
        atm.start();

        scanner.close();
    }
}
