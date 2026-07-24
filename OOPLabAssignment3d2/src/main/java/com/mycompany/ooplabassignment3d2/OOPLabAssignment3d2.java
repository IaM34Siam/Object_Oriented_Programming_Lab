package com.mycompany.ooplabassignment3d2;
import java.util.Scanner;

public class OOPLabAssignment3d2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Input number of terms is: ");
        int n = scanner.nextInt();

        int sum = 0;

        System.out.println("The odd numbers are:");
        for (int i = 1, count = 0; count < n; i += 2) {
            System.out.println(i);
            sum += i;
            count++;
        }

        System.out.println("The Sum Of Odd Natural Numbers up to " + n + " terms is: " +sum);
    }
}
