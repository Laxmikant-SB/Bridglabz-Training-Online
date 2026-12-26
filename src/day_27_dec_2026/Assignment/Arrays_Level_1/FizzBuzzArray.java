package day_27_dec_2026.Assignment.Arrays_Level_1;

import java.util.Scanner;

public class FizzBuzzArray {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declaration
        int number;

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

        // Create String array to store FizzBuzz results
        String[] results = new String[number];

        // Calculate and store FizzBuzz results
        for (int i = 1; i <= results.length; i++) {

            // Check multiples of both 3 and 5 first
            if (i % 3 == 0 && i % 5 == 0) {
                results[i - 1] = "FizzBuzz";
            }

            // Check multiples of 3
            else if (i % 3 == 0) {
                results[i - 1] = "Fizz";
            }

            // Check multiples of 5
            else if (i % 5 == 0) {
                results[i - 1] = "Buzz";
            }

            // Store number as String
            else {
                results[i - 1] = String.valueOf(i);
            }
        }

        // Display results from the String array
        System.out.println("\nFizzBuzz Results:");

        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + (i + 1) + " = " + results[i]);
        }

        // Close Scanner
        scanner.close();
    }
}