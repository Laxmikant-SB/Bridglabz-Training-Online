package day_26_dec_2026.Assignment.Level_2;

import java.util.Scanner;

// Class to implement FizzBuzz using while loop
class FizzBuzzWhile {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get user input
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the number is positive
        if (number > 0) {
            // Initialize counter
            int counter = 1;

            // Iterate using while loop
            while (counter <= number) {
                // Check multiples of both 3 and 5 first
                if (counter % 3 == 0 && counter % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (counter % 3 == 0) {
                    System.out.println("Fizz");
                } else if (counter % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(counter);
                }

                // Increment counter
                counter++;
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}
