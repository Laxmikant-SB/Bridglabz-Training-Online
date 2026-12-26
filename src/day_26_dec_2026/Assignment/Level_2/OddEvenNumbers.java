package day_26_dec_2026.Assignment.Level_2;

import java.util.Scanner;

// Class to print odd and even numbers
class OddEvenNumbers {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get user input
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the number is natural
        if (number >= 1) {
            // Iterate from 1 to the given number
            for (int i = 1; i <= number; i++) {
                // Check whether the current number is even or odd
                if (i % 2 == 0) {
                    System.out.println(i + " is Even");
                } else {
                    System.out.println(i + " is Odd");
                }
            }
        } else {
            System.out.println("The number is not a natural number.");
        }

        // Close Scanner
        input.close();
    }
}
