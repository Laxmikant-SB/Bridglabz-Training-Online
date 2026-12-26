package day_27_dec_2026.Assignment.Arrays_Level_1;

import java.util.Scanner;

public class DynamicFactors {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declaration
        int number;
        int maxFactor = 10;
        int index = 0;

        // Create initial factors array
        int[] factors = new int[maxFactor];

        // Get positive integer input
        System.out.print("Enter a positive integer: ");

        // Input validation
        while (true) {

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter an integer.");
                scanner.next();
                System.out.print("Enter a positive integer: ");
                continue;
            }

            number = scanner.nextInt();

            if (number > 0) {
                break;
            }

            System.out.println("Number must be greater than zero.");
            System.out.print("Enter a positive integer: ");
        }

        // Find factors and store them in the array
        for (long factor = 1; factor <= number; factor++) {

            // Check whether the number is divisible
            if (number % factor == 0) {

                // Check whether array is full
                if (index == maxFactor) {

                    // Double the array capacity
                    maxFactor = maxFactor * 2;

                    // Create temporary array
                    int[] temporaryArray = new int[maxFactor];

                    // Copy existing elements
                    for (int i = 0; i < index; i++) {
                        temporaryArray[i] = factors[i];
                    }

                    // Assign temporary array back
                    factors = temporaryArray;
                }

                // Store factor
                factors[index] = (int) factor;
                index++;
            }
        }

        // Display all factors
        System.out.println("\nFactors of " + number + ":");

        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }

        System.out.println();

        // Display number of factors
        System.out.println("Total Factors: " + index);

        // Close Scanner
        scanner.close();
    }
}