
public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("12345", 1000);

        acc.deposit(500);
        acc.withdraw(300);

        System.out.println("Final Balance: " + acc.getBalance());
    }
}