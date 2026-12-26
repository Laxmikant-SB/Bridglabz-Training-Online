package day_26_dec_2026.Assignment.Level_3;

import java.util.Scanner;

// Class to check whether a number is abundant
class AbundantNumber {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Initialize sum of proper divisors
        long sum = 0;

        // Check whether number is positive
        if (number > 0) {
            // Find all proper divisors
            for (int i = 1; i < number; i++) {
                // Check whether i divides number exactly
                if (number % i == 0) {
                    sum += i;
                }
            }

            // Compare divisor sum with original number
            if (sum > number) {
                System.out.println(number + " is an Abundant Number.");
            } else {
                System.out.println(number + " is not an Abundant Number.");
            }

            // Display divisor sum
            System.out.println("Sum of proper divisors: " + sum);
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}
