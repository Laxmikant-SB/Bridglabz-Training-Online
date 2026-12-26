package day_27_dec_2026.Assignment.Arrays_Level_1;

import java.util.Scanner;

public class MultiplicationTableSixToNine {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declaration
        int number;
        int startMultiplier = 6;
        int endMultiplier = 9;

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
        int[] results = new int[endMultiplier - startMultiplier + 1];

        // Calculate and store results
        for (int i = startMultiplier; i <= endMultiplier; i++) {
            results[i - startMultiplier] = number * i;
        }

        // Display multiplication table
        System.out.println("\nMultiplication Table from 6 to 9:");

        for (int i = 0; i < results.length; i++) {

            int multiplierValue = startMultiplier + i;

            System.out.println(number + " * " + multiplierValue
                    + " = " + results[i]);
        }

        // Close Scanner
        scanner.close();
    }
}