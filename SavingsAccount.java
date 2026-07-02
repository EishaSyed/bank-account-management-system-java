public class SavingsAccount extends Account {

    private double interestRate = 0.05; // 5% interest

    // constructor
    public SavingsAccount(String accountHolder, int accountNumber, double balance) {
        super(accountHolder, accountNumber, balance);
    }

    // calculate interest — 5% of balance
    @Override
    public void calculateInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Interest calculated at 5%");
        System.out.println("Interest Amount: Rs. " + interest);
        System.out.println("New Balance: Rs. " + balance);
    }

    // override display to show account type
    @Override
    public void displayDetails() {
        super.displayDetails(); // call parent's displayDetails first
        System.out.println("Account Type   : Savings Account");
        System.out.println("Interest Rate  : 5%");
        System.out.println("===========================");
    }
}