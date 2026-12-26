package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to perform a countdown using a while loop
public class WhileCountdown {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get countdown starting number
        System.out.print("Enter countdown number: ");
        int counter = input.nextInt();

        // Repeat while counter is greater than or equal to 1
        while (counter >= 1) {

            // Print the current countdown number
            System.out.println(counter);

            // Decrease counter by 1
            counter--;
        }

        // Display launch message
        System.out.println("Rocket Launched!");

        // Close Scanner
        input.close();
    }
}