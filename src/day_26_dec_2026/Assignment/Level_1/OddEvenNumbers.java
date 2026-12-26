package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to print whether numbers from 1 to n are odd or even
public class OddEvenNumbers {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check whether the number is a positive natural number
        if (number > 0) {

            // Iterate from 1 through the entered number
            for (int counter = 1; counter <= number; counter++) {

                // Check whether the current number is even or odd
                if (counter % 2 == 0) {
                    System.out.println(counter + " is Even");
                } else {
                    System.out.println(counter + " is Odd");
                }
            }

        } else {

            // Display message for invalid input
            System.out.println("Not a natural number.");
        }

        // Close Scanner
        input.close();
    }
}