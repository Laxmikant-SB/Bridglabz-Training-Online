package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;


// Class to check whether a number is divisible by 5
public class DivisibilityByFive {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare the fixed divisor
        int divisor = 5;

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check whether the number is divisible by 5
        boolean isDivisible = number % divisor == 0;

        // Display the result
        System.out.println("Is the number " + number
                + " divisible by 5? " + isDivisible);

        // Close Scanner
        input.close();
    }
}