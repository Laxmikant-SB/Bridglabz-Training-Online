package day_26_dec_2026.Assignment.Level_2;

import java.util.Scanner;

// Class to find multiples below 100 using while loop
class MultiplesBelow100While {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer below 100: ");
        int number = input.nextInt();

        // Check whether number is positive and below 100
        if (number > 0 && number < 100) {
            System.out.println("Multiples of " + number + " below 100:");

            // Initialize counter
            int counter = number;

            // Iterate until counter reaches 100
            while (counter < 100) {
                // Display current multiple
                System.out.println(counter);

                // Move to next multiple
                counter += number;
            }
        } else {
            System.out.println("Enter a number between 1 and 99.");
        }

        // Close Scanner
        input.close();
    }
}
