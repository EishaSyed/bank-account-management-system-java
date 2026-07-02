import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Account account = null; // base class reference — this is polymorphism!

        // account creation
        System.out.println("======= BANK ACCOUNT SYSTEM =======");
        System.out.println("Select Account Type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Enter choice: ");
        int accountType = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Account Number: ");
        int accountNumber = scanner.nextInt();
        System.out.print("Enter Initial Balance: Rs. ");
        double balance = scanner.nextDouble();

        // create the right account type based on user choice
        if (accountType == 1) {
            account = new SavingsAccount(name, accountNumber, balance);
            System.out.println("Savings Account created successfully!");
        } else if (accountType == 2) {
            account = new CurrentAccount(name, accountNumber, balance);
            System.out.println("Current Account created successfully!");
        } else {
            System.out.println("Invalid account type!");
            return;
        }

        // main menu
        int choice;
        do {
            System.out.println("\n======= MAIN MENU =======");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Calculate Interest");
            System.out.println("5. Display Account Details");
            System.out.println("6. Exit");
            System.out.println("=========================");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Enter amount to deposit: Rs. ");
                double amount = scanner.nextDouble();
                account.deposit(amount);

            } else if (choice == 2) {
                System.out.print("Enter amount to withdraw: Rs. ");
                double amount = scanner.nextDouble();
                account.withdraw(amount);

            } else if (choice == 3) {
                account.checkBalance();

            } else if (choice == 4) {
                account.calculateInterest();

            } else if (choice == 5) {
                account.displayDetails();

            } else if (choice == 6) {
                System.out.println("Thank you for using our banking system. Goodbye!");

            } else {
                System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}