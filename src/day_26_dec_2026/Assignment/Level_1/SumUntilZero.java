package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to calculate the sum until the user enters zero
public class SumUntilZero {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Initialize the total sum
        double total = 0.0;

        // Get the first number from user
        System.out.print("Enter a number (0 to stop): ");
        double number = input.nextDouble();

        // Continue accepting numbers until zero is entered
        while (number != 0) {

            // Add the entered number to the total
            total = total + number;

            // Get the next number from user
            System.out.print("Enter a number (0 to stop): ");
            number = input.nextDouble();
        }

        // Display the final sum
        System.out.println("Total sum = " + total);

        // Close Scanner
        input.close();
    }
}