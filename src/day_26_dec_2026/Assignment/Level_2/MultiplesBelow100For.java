package day_26_dec_2026.Assignment.Level_2;

import java.util.Scanner;

// Class to find multiples below 100 using for loop
class MultiplesBelow100For {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer below 100: ");
        int number = input.nextInt();

        // Check whether number is positive and below 100
        if (number > 0 && number < 100) {
            System.out.println("Multiples of " + number + " below 100:");

            // Iterate from 1 to 99
            for (int i = 1; i < 100; i++) {
                // Check whether i is a multiple of number
                if (i % number == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Enter a number between 1 and 99.");
        }

        // Close Scanner
        input.close();
    }
}
