import java.util.Scanner;

public class Exercise5 {
    public static void main(String[] args) {
        Scanner h = new Scanner(System.in);
        int[] numbers = new int[10];

        System.out.println("Enter 10 integers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = h.nextInt();
        }

        System.out.print("Enter a divisor: ");
        int divisor = h.nextInt();

        System.out.println("Multiples of " + divisor + ":");
        boolean found = false;
        for (int num : numbers) {
            if (num % divisor == 0) {
                System.out.println(num);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No multiples found.");
        }
    }
}