package day_27_dec_2026.Assignment.Arrays_Level_1;

import java.util.Scanner;

public class FootballTeamHeight {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declaration and array creation
        double[] heights = new double[11];
        double sum = 0.0;
        double mean;

        // Get heights of all 11 players
        for (int i = 0; i < heights.length; i++) {

            System.out.print("Enter height of player " + (i + 1) + " (cm): ");

            // Input validation
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input! Enter a valid height.");
                scanner.next();
                System.out.print("Enter height of player " + (i + 1) + " (cm): ");
            }

            double height = scanner.nextDouble();

            // Validate positive height
            while (height <= 0) {
                System.out.println("Height must be greater than zero.");
                System.out.print("Enter height of player " + (i + 1) + " (cm): ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input! Enter a valid height.");
                    scanner.next();
                    System.out.print("Enter height of player " + (i + 1) + " (cm): ");
                }

                height = scanner.nextDouble();
            }

            // Store valid height
            heights[i] = height;
        }

        // Calculate sum of all heights
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        // Calculate mean height
        mean = sum / heights.length;

        // Display results
        System.out.println("\nTotal Height: " + sum + " cm");
        System.out.printf("Mean Height: %.2f cm%n", mean);

        // Close Scanner
        scanner.close();
    }
}