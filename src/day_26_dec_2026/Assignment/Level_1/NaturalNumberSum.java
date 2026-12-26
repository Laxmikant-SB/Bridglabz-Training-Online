package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to calculate the sum of the first n natural numbers
public class NaturalNumberSum {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check whether the number is a positive natural number
        if (number > 0) {

            // Calculate the sum using the formula
            int sum = number * (number + 1) / 2;

            // Display the result
            System.out.println("The sum of " + number
                    + " natural numbers is " + sum);

        } else {

            // Display a message for an invalid natural number
            System.out.println("The number " + number
                    + " is not a natural number");
        }

        // Close Scanner
        input.close();
    }
}