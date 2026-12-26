package day_26_dec_2026.Assignment.Level_3;

import java.util.Scanner;

// Class to check Armstrong number using sum of cubes
class ArmstrongNumber {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Store original number and initialize sum
        int originalNumber = number;
        int tempNumber = number;
        int sum = 0;

        // Check whether number is positive
        if (number >= 0) {
            // Extract and process every digit
            while (tempNumber != 0) {
                // Get last digit
                int digit = tempNumber % 10;

                // Calculate cube of digit and add to sum
                int cube = digit * digit * digit;
                sum += cube;

                // Remove last digit
                tempNumber = tempNumber / 10;
            }

            // Compare sum with original number
            if (sum == originalNumber) {
                System.out.println(originalNumber + " is an Armstrong Number.");
            } else {
                System.out.println(originalNumber + " is not an Armstrong Number.");
            }
        } else {
            System.out.println("Please enter a non-negative integer.");
        }

        // Close Scanner
        input.close();
    }
}
