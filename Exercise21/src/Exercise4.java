import java.util.Scanner;

public class Exercise4 {
    public static void main(String[] args) {
        Scanner c = new Scanner(System.in);
        int[] numbers = new int[8];
        boolean found = false;

        System.out.println("Enter 8 integers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = c.nextInt();
        }

        System.out.println("Numbers greater than 100:");
        for (int num : numbers) {
            if (num > 100) {
                System.out.println(num);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No numbers greater than 100");
        }
    }
}