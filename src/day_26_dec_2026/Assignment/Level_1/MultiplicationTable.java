package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to print multiplication table from 6 to 9
public class MultiplicationTable {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Generate multiplication table from 6 through 9
        for (int counter = 6; counter <= 9; counter++) {

            // Calculate multiplication result
            int result = number * counter;

            // Display multiplication
            System.out.println(number + " * " + counter + " = " + result);
        }

        // Close Scanner
        input.close();
    }
}