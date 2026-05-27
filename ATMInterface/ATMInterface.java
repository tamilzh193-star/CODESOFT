import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {

    private double balance;

    private ArrayList<String> transactions = new ArrayList<>();

    public BankAccount(double initialBalance) {
        balance = initialBalance;
        transactions.add("Account created with balance: ₹" + initialBalance);
    }

    public void deposit(double amount) {

        if (amount > 0) {

            balance += amount;

            transactions.add("Deposited: ₹" + amount);

            System.out.println("₹" + amount + " deposited successfully.");

        } else {

            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid withdrawal amount.");

        } else if (amount > balance) {

            System.out.println("Insufficient balance.");

        } else {

            balance -= amount;

            transactions.add("Withdrawn: " + amount);

            System.out.println("₹" + amount + " withdrawn successfully.");
        }
    }

    public void checkBalance() {

        System.out.println("Current Balance: " + balance);
    }

    public void showTransactions() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }
}

class ATM {

    private BankAccount account;

    public ATM(BankAccount account) {
        this.account = account;
    }

    public void showMenu() {

        Scanner sc = new Scanner(System.in);

        int correctPin = 1234;

        System.out.println("==================================");
        System.out.println("         ATM INTERFACE");
        System.out.println("==================================");

        System.out.print("Enter ATM PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin != correctPin) {

            System.out.println("Incorrect PIN. Access Denied.");
            return;
        }

        int choice;

        do {

            System.out.println("\n========= ATM MENU =========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    account.checkBalance();
                    break;

                case 2:

                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();

                    account.deposit(depositAmount);
                    break;

                case 3:

                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();

                    account.withdraw(withdrawAmount);
                    break;

                case 4:

                    account.showTransactions();
                    break;

                case 5:

                    System.out.println("Thank you for using ATM!");
                    break;

                default:

                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}

public class ATMInterface {

    public static void main(String[] args) {

        BankAccount userAccount = new BankAccount(5000);

        ATM atm = new ATM(userAccount);

        atm.showMenu();
    }
}