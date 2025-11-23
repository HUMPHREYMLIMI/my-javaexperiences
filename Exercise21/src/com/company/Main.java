package com.company;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner hd = new Scanner(System.in);
        int[] numbers = new int[6];
        int count = 0;

        System.out.println("Enter 6 integers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = hd.nextInt();
            if (numbers[i] > 0) {
                count++;
            }
        }

        System.out.println("Number of positive integers: " + count);
    }
}
