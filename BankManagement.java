import java.util.Scanner;

class BankAccount {
    String accountHolderName;
    int accountNumber;
    double balance;

    public BankAccount (String name, int accNum, double initialDeposit) {
        this.accountHolderName = name;
        this.accountNumber = accNum;
        if (initialDeposit >= 0) {
            this.balance = initialDeposit;
        } else {
            this.balance = 0.0;
            System.out.println("The initial deposit cannot be negative, so the balance has been set to 0");
        }
    }

    public void displayAccountInfo() {
        System.out.println("\n---Account Details---");
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: Rs. " + balance);
    }
}

public class BankManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--Welcome to Java Bank Management System---");

        System.out.println("Enter the customer name: ");
        String name = scanner.nextLine();

        System.out.println("Enter the account number: ");
        int accNum = scanner.nextInt();

        System.out.println("Enter the initial deposit amount: Rs. ");
        double deposit = scanner.nextDouble();

        BankAccount myAccount = new BankAccount(name, accNum, deposit);

        myAccount.displayAccountInfo();

        scanner.close();
    }
}