package day_26_dec_2026.Assignment.Level_3;

import java.util.Scanner;

// Class to count digits in an integer
class DigitCounter {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // Store absolute value using long to handle Integer.MIN_VALUE
        long tempNumber = Math.abs((long) number);

        // Initialize digit count
        int count = 0;

        // Handle zero separately
        if (tempNumber == 0) {
            count = 1;
        } else {
            // Count digits by removing the last digit
            while (tempNumber != 0) {
                tempNumber = tempNumber / 10;
                count++;
            }
        }

        // Display digit count
        System.out.println("Number of digits in " + number + " = " + count);

        // Close Scanner
        input.close();
    }
}
