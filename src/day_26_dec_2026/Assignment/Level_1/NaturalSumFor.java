package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to calculate natural number sum using for loop and formula
public class NaturalSumFor {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check whether the number is a positive natural number
        if (number > 0) {

            // Initialize the loop-based sum
            int sumUsingLoop = 0;

            // Calculate sum using for loop
            for (int counter = 1; counter <= number; counter++) {

                // Add current counter to the sum
                sumUsingLoop = sumUsingLoop + counter;
            }

            // Calculate sum using the mathematical formula
            int sumUsingFormula = number * (number + 1) / 2;

            // Display both results
            System.out.println("Sum using for loop = " + sumUsingLoop);
            System.out.println("Sum using formula = " + sumUsingFormula);

            // Compare the two results
            if (sumUsingLoop == sumUsingFormula) {
                System.out.println("Both results match.");
            } else {
                System.out.println("Both results do not match.");
            }

        } else {

            // Display message for invalid input
            System.out.println("Not a natural number.");
        }

        // Close Scanner
        input.close();
    }
}