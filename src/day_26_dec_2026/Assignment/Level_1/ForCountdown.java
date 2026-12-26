package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to perform a countdown using a for loop
public class ForCountdown {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get countdown starting number
        System.out.print("Enter countdown number: ");
        int number = input.nextInt();

        // Count down from the entered number to 1
        for (int counter = number; counter >= 1; counter--) {

            // Print the current countdown number
            System.out.println(counter);
        }

        // Display launch message
        System.out.println("Rocket Launched!");

        // Close Scanner
        input.close();
    }
}