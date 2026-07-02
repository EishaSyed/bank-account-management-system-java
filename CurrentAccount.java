public class CurrentAccount extends Account {

    private double interestRate = 0.02; // 2% interest
    private double overdraftLimit = 10000; // can go Rs.10000 below zero

    // constructor
    public CurrentAccount(String accountHolder, int accountNumber, double balance) {
        super(accountHolder, accountNumber, balance);
    }

    // override withdraw — current account allows overdraft
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        if (amount > balance + overdraftLimit) {
            System.out.println("Overdraft limit exceeded!");
            System.out.println("Maximum you can withdraw: Rs. " + (balance + overdraftLimit));
            return;
        }
        balance -= amount;
        System.out.println("Rs. " + amount + " withdrawn successfully!");
        if (balance < 0) {
            System.out.println("Warning: Account is in overdraft! Current Balance: Rs. " + balance);
        }
    }

    // calculate interest — 2% of balance
    @Override
    public void calculateInterest() {
        if (balance <= 0) {
            System.out.println("No interest on negative balance!");
            return;
        }
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Interest calculated at 2%");
        System.out.println("Interest Amount: Rs. " + interest);
        System.out.println("New Balance: Rs. " + balance);
    }

    // override display to show account type
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Account Type   : Current Account");
        System.out.println("Interest Rate  : 2%");
        System.out.println("Overdraft Limit: Rs. " + overdraftLimit);
        System.out.println("===========================");
    }
}