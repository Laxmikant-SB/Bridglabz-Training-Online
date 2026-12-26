package day_26_dec_2026.Assignment.Level_2;

import java.util.Scanner;

// Class to calculate power using while loop
class PowerWhile {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get base and power from user
        System.out.print("Enter the base number: ");
        int number = input.nextInt();

        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Initialize result and counter
        long result = 1;
        int counter = 0;

        // Check whether inputs are non-negative
        if (number >= 0 && power >= 0) {
            // Multiply number by itself power times
            while (counter < power) {
                result = result * number;
                counter++;
            }

            // Display result
            System.out.println(number + " raised to power " +
                               power + " = " + result);
        } else {
            System.out.println("Please enter non-negative integers.");
        }

        // Close Scanner
        input.close();
    }
}
