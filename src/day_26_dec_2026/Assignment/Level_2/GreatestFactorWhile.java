package day_26_dec_2026.Assignment.Level_2;

import java.util.Scanner;

// Class to find greatest factor except the number itself
class GreatestFactorWhile {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Initialize greatest factor and counter
        int greatestFactor = 1;
        int counter = number - 1;

        // Check whether the number is positive
        if (number > 0) {
            // Search backward until a factor is found
            while (counter >= 1) {
                // Check whether counter is a factor
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }

                // Decrement counter
                counter--;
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
