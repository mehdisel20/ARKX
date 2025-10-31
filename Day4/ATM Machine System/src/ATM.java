import java.util.ArrayList;
import java.util.Scanner;

public class ATM {
    private String accountNumber;
    private int pin;
    private double balance;
    private ArrayList<String> transactionHistory = new ArrayList<>();

    public ATM(String accountNumber, int pin , double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean verifyPin(int enteredPin) {
        return this.pin == enteredPin;
    }

    public void deposit(double amount){
        if (amount > 0){
            balance += amount;
            transactionHistory.add("Deposited: $" + amount);
            System.out.println("$" + amount + " deposited successfully");
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount){
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds.");
        } else {
            balance -= amount;
            transactionHistory.add("withdrew: $" + amount);
            System.out.println("$" + amount + " withdrawn successfully");
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: $" + balance);
    }

    public void showTransactionHistory() {
        System.out.println("\nTransaction History:");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String t : transactionHistory) {
                System.out.println("- " + t);
            }
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Création d’un compte
        ATM userAccount = new ATM("123456789", 1234, 500.0);

        System.out.println("=== Welcome to the ATM ===");
        System.out.print("Enter your account number: ");
        String enteredAccount = in.nextLine();

        if (!enteredAccount.equals(userAccount.accountNumber)) {
            System.out.println("❌ Invalid account number.");
            return;
        }

        System.out.print("Enter your PIN: ");
        int enteredPin = in.nextInt();

        if (!userAccount.verifyPin(enteredPin)) {
            System.out.println("❌ Incorrect PIN. Access denied.");
            return;
        }

        int choice;
        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            choice = in.nextInt();

            switch (choice) {
                case 1:
                    userAccount.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = in.nextDouble();
                    userAccount.deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = in.nextDouble();
                    userAccount.withdraw(withdrawAmount);
                    break;
                case 4:
                    userAccount.showTransactionHistory();
                    break;
                case 5:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("❌ Invalid option. Try again.");
            }
        } while (choice != 5);

        in.close();
    }

}
