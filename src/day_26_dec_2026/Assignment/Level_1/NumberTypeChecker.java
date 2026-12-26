package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to identify whether a number is positive, negative, or zero
public class NumberTypeChecker {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check the type of number
        if (number > 0) {

            // Number is positive
            System.out.println("Positive");

        } else if (number < 0) {

            // Number is negative
            System.out.println("Negative");

        } else {

            // Number is zero
            System.out.println("Zero");
        }

        // Close Scanner
        input.close();
    }
}