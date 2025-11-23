

import java.util.Scanner;
public class Exercise2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] numbers = new int[6];

        System.out.println("Enter 6 integers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = s.nextInt();
        }

        int largest = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        System.out.println("The largest number is: " + largest);
    }
}
