public class  BankAccount {
    private String accountNumber;
    private double balance;

    // TODO: constructor
    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // TODO: deposit method (only positive amounts)
    public void deposit(double amount) {
        if (amount > 0) {
           balance += amount;
        } else {
            System.out.println("Deposit must be positive!");
        }
    }

    // TODO: withdraw method (check balance first)
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
           balance-= amount;
        } else {
            System.out.println("Invalid withdrawal amount!");
        }
    }

    // TODO: getter for balance
    public double getBalance() {
        return balance ;
    }
}

