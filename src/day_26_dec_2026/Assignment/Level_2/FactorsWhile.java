package day_26_dec_2026.Assignment.Level_2;

import java.util.Scanner;

// Class to find factors using while loop
class FactorsWhile {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the number is positive
        if (number > 0) {
            System.out.println("Factors of " + number + " are:");

            // Initialize counter
            int counter = 1;

            // Check every number less than the given number
            while (counter < number) {
                // Check whether counter is a factor
                if (number % counter == 0) {
                    System.out.println(counter);
                }

                // Increment counter
                counter++;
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
