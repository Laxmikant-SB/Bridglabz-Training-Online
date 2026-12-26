package day_27_dec_2026.Assignment.Arrays_Level_1;

import java.util.Scanner;

public class OddEvenArrays {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declaration
        int number;

        // Get natural number from the user
        System.out.print("Enter a natural number: ");

        // Input validation
        while (true) {

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter a positive integer.");
                scanner.next();
                System.out.print("Enter a natural number: ");
                continue;
            }

            number = scanner.nextInt();

            if (number > 0) {
                break;
            }

            System.out.println("Number must be greater than zero.");
            System.out.print("Enter a natural number: ");
        }

        // Create odd and even arrays
        int arraySize = number / 2 + 1;

        int[] oddNumbers = new int[arraySize];
        int[] evenNumbers = new int[arraySize];

        // Declare separate index variables
        int oddIndex = 0;
        int evenIndex = 0;

        // Separate odd and even numbers
        for (int i = 1; i <= number; i++) {

            // Store odd numbers
            if (i % 2 != 0) {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }

            // Store even numbers
            else {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            }
        }

        // Display odd numbers
        System.out.println("\nOdd Numbers:");

        for (int i = 0; i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + " ");
        }

        // Display even numbers
        System.out.println("\n\nEven Numbers:");

        for (int i = 0; i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + " ");
        }

        System.out.println();

        // Close Scanner
        scanner.close();
    }
}