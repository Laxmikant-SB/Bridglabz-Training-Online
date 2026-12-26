package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to calculate the sum until zero or a negative number is entered
public class SumUntilNegative {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Initialize the total sum
        double total = 0.0;

        // Run an infinite loop until break is executed
        while (true) {

            // Get a number from user
            System.out.print("Enter a number: ");
            double number = input.nextDouble();

            // Stop the loop if the number is zero or negative
            if (number <= 0) {
                break;
            }

            // Add the positive number to the total
            total = total + number;
        }

        // Display the final sum
        System.out.println("Total sum = " + total);

        // Close Scanner
        input.close();
    }
}