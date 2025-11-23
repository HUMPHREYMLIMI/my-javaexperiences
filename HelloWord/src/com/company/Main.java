package com.company;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];
        int countPositive = 0;

        System.out.println("Enter 5 integers:");
        for (int i = 0; i < 5; i++) {
            numbers[i] = scanner.nextInt();
            if (numbers[i] > 0) {
                countPositive++;
            }
        }

        System.out.println("Number of positive integers: " + countPositive);
    }
}
