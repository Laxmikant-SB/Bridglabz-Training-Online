package day_26_dec_2026.Assignment.Level_3;

import java.util.Scanner;

// Class to check whether a number is a Harshad number
class HarshadNumber {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Store original number and initialize digit sum
        int originalNumber = number;
        int tempNumber = number;
        int sum = 0;

        // Check whether number is positive
        if (number > 0) {
            // Calculate sum of digits
            while (tempNumber != 0) {
                // Extract last digit
                int digit = tempNumber % 10;

                // Add digit to sum
                sum += digit;

                // Remove last digit
                tempNumber = tempNumber / 10;
            }

            // Check divisibility by digit sum
            if (originalNumber % sum == 0) {
                System.out.println(originalNumber + " is a Harshad Number.");
            } else {
                System.out.println(originalNumber + " is not a Harshad Number.");
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}
