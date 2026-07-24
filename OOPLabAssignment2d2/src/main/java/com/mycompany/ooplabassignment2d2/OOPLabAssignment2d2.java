package com.mycompany.ooplabassignment2d2;

import java.util.Scanner;

public class OOPLabAssignment2d2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5];
        int sum = 0;
        
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            numbers[i] = scanner.nextInt();
            sum += numbers[i];
        }

        double avg = sum / 5.0;

        System.out.println("Sum of the numbers: " + sum);
        System.out.println("Average of the numbers: " + avg);

        // Close the scanner object-.-
        scanner.close();
    }
}

