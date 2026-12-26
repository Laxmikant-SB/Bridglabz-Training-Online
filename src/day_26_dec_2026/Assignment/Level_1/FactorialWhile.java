package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to calculate factorial using while loop
public class FactorialWhile {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();

        // Check whether the number is non-negative
        if (number >= 0) {

            // Initialize factorial and counter
            long factorial = 1;
            int counter = 1;

            // Calculate factorial using while loop
            while (counter <= number) {

                // Multiply factorial by current counter
                factorial = factorial * counter;

                // Move to the next number
                counter++;
            }

            // Display factorial
            System.out.println("Factorial of " + number + " = " + factorial);

        } else {

            // Display message for invalid input
            System.out.println("Factorial is not defined for negative numbers.");
        }

        // Close Scanner
        input.close();
    }
}