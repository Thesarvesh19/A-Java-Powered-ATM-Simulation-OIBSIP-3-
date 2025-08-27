import java.util.ArrayList;
import java.util.Scanner;

class ATM {
    @SuppressWarnings("FieldMayBeFinal")
    private String userId;
    @SuppressWarnings("FieldMayBeFinal")
    private String userPin;
    private double balance;
    @SuppressWarnings("FieldMayBeFinal")
    private ArrayList<String> transactionHistory;

    private final String RESET = "\u001B[0m";
    private final String GREEN = "\u001B[32m";
    private final String RED = "\u001B[31m";
    private final String YELLOW = "\u001B[33m";
    private final String CYAN = "\u001B[36m";

    public ATM(String userId, String userPin) {
        this.userId = userId;
        this.userPin = userPin;
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
    }

    public boolean login(String id, String pin) {
        return userId.equals(id) && userPin.equals(pin);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: ₹" + amount);
            System.out.println(GREEN + " Deposited ₹" + amount + RESET);
        } else {
            System.out.println(RED + " Invalid deposit amount." + RESET);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrew: ₹" + amount);
            System.out.println(GREEN + " Withdrew ₹" + amount + RESET);
        } else {
            System.out.println(RED + " Insufficient balance or invalid amount." + RESET);
        }
    }

    public void transfer(double amount, String recipient) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Transferred ₹" + amount + " to " + recipient);
            System.out.println(GREEN + " Transferred ₹" + amount + " to " + recipient + RESET);
        } else {
            System.out.println(RED + " Insufficient balance or invalid amount." + RESET);
        }
    }

    public void showTransactionHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.println(YELLOW + " No transactions yet." + RESET);
        } else {
            System.out.println(CYAN + "\n--- Transaction History ---" + RESET);
            for (String transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
    }

    public void showBalance() {
        System.out.println(CYAN + " Current Balance: ₹" + balance + RESET);
    }
}

public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM("sarvesh", "2025"); 

        System.out.println("\u001B[36m=== Welcome to the ATM ===\u001B[0m");
        System.out.print("Enter User ID: ");
        String id = sc.nextLine();
        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if (!atm.login(id, pin)) {
            System.out.println("\u001B[31m Invalid credentials. Exiting...\u001B[0m");
            sc.close();
            return;
        }

        int choice;
        do {
            System.out.println("\n\u001B[33m--- ATM Menu ---\u001B[0m");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Quit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    atm.showTransactionHistory();
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ₹");
                    atm.withdraw(sc.nextDouble());
                    break;
                case 3:
                    System.out.print("Enter amount to deposit: ₹");
                    atm.deposit(sc.nextDouble());
                    break;
                case 4:
                    System.out.print("Enter recipient name: ");
                    sc.nextLine(); 
                    String recipient = sc.nextLine();
                    System.out.print("Enter amount to transfer: ₹");
                    atm.transfer(sc.nextDouble(), recipient);
                    break;
                case 5:
                    atm.showBalance();
                    break;
                case 6:
                    System.out.println("\u001B[32m Thank you for using the ATM!\u001B[0m");
                    break;
                default:
                    System.out.println("\u001B[31m Invalid choice, try again.\u001B[0m");
            }
        } while (choice != 6);

        sc.close();
    }
}

