package day_26_dec_2026.Assignment.Level_2;

import java.util.Scanner;

// Class to find factors using for loop
class FactorsFor {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the number is positive
        if (number > 0) {
            System.out.println("Factors of " + number + " are:");

            // Check every number from 1 to number - 1
            for (int i = 1; i < number; i++) {
                // Check whether i is a factor
                if (number % i == 0) {
                    System.out.println(i);
                }
            }

            // Print the number itself as a factor
            System.out.println(number);
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}
