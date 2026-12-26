package day_27_dec_2026.Assignment.Arrays_Level_1;

import java.util.Scanner;

public class MultiplicationTable {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declaration
        int number;
        int multiplier = 10;

        // Input validation
        System.out.print("Enter a number: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Enter an integer.");
            scanner.next();
            System.out.print("Enter a number: ");
        }

        // Store user input
        number = scanner.nextInt();

        // Create array to store multiplication results
        int[] results = new int[multiplier];

        // Calculate and store multiplication results
        for (int i = 1; i <= results.length; i++) {
            results[i - 1] = number * i;
        }

        // Display multiplication table
        System.out.println("\nMultiplication Table:");

        for (int i = 0; i < results.length; i++) {
            int multiplierValue = i + 1;

            System.out.println(number + " * " + multiplierValue
                    + " = " + results[i]);
        }

        // Close Scanner
        scanner.close();
    }
}