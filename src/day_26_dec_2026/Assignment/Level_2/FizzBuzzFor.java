package day_26_dec_2026.Assignment.Level_2;

import java.util.Scanner;

// Class to implement FizzBuzz using for loop
class FizzBuzzFor {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get user input
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the number is positive
        if (number > 0) {
            // Iterate from 1 to the given number
            for (int i = 1; i <= number; i++) {
                // Check multiples of both 3 and 5 first
                if (i % 3 == 0 && i % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (i % 3 == 0) {
                    System.out.println("Fizz");
                } else if (i % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}
