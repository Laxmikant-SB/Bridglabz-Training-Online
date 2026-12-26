package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to check whether a person can vote
public class VotingEligibility {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get age from user
        System.out.print("Enter your age: ");
        int age = input.nextInt();

        // Check voting eligibility
        if (age >= 18) {

            // Display eligible message
            System.out.println("The person's age is "
                    + age + " and can vote.");

        } else {

            // Display not eligible message
            System.out.println("The person's age is "
                    + age + " and cannot vote.");
        }

        // Close Scanner
        input.close();
    }
}