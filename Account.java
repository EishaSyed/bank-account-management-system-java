public abstract class Account {

    protected String accountHolder;
    protected int accountNumber;
    protected double balance;

    // constructor
    public Account(String accountHolder, int accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // deposit money
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        balance += amount;
        System.out.println("Rs. " + amount + " deposited successfully!");
    }

    // withdraw money
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return;
        }
        balance -= amount;
        System.out.println("Rs. " + amount + " withdrawn successfully!");
    }

    // check balance
    public void checkBalance() {
        System.out.println("Current Balance: Rs. " + balance);
    }

    // display account details
    public void displayDetails() {
        System.out.println("\n===== ACCOUNT DETAILS =====");
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Balance        : Rs. " + balance);
    }

    // abstract method — every child class MUST implement this differently
    public abstract void calculateInterest();
}