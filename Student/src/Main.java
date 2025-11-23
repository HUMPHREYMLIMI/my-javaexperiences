public class Main {
    public static void main(String[] args) {


        Student student1 = new Student();
        student1.name = "Alice";
        student1.age = 20;

        Student student2 = new Student();
        student2.name = "Bob";
        student2.age = 22;

        System.out.println("Student 1: " + student1.name + ", Age: " + student1.age);
        System.out.println("Student 2: " + student2.name + ", Age: " + student2.age);

        Circle circle1 = new Circle();
        circle1.radius = 5;

        Circle circle2 = new Circle();
        circle2.radius = 7;

        System.out.println("\nCircle 1: Radius = " + circle1.radius +
                ", Area = " + circle1.Area() +
                ", Circumference = " + circle1.Circumference());

        System.out.println("Circle 2: Radius = " + circle2.radius +
                ", Area = " + circle2.Area() +
                ", Circumference = " + circle2.Circumference());


        BankAccount account = new BankAccount();
        account.accountNumber = "12345";
        account.balance = 0;

        account.deposit(1000);
        account.withdraw(300);

        System.out.println("\nAccount Number: " + account.accountNumber +
                ", Final Balance = " + account.balance);
    }
}