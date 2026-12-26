package day_26_dec_2026.Assignment.Level_2;

import java.util.Scanner;

// Class to find greatest factor except the number itself
class GreatestFactorFor {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Initialize greatest factor
        int greatestFactor = 1;

        // Check whether the number is positive
        if (number > 0) {
            // Search backward from number - 1 to 1
            for (int i = number - 1; i >= 1; i--) {
                // Check whether i is a factor
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }

            // Display greatest factor
            System.out.println("Greatest factor of " + number +
                               " except itself is " + greatestFactor);
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}
