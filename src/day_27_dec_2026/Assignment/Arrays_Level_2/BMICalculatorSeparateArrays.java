package day_27_dec_2026.Assignment.Arrays_Level_2;

import java.util.Scanner;

public class BMICalculatorSeparateArrays {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Get number of persons
        int number;

        System.out.print("Enter number of persons: ");

        // Input validation
        while (true) {

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter a positive integer.");
                scanner.next();
                System.out.print("Enter number of persons: ");
                continue;
            }

            number = scanner.nextInt();

            if (number > 0) {
                break;
            }

            System.out.println("Number of persons must be greater than zero.");
            System.out.print("Enter number of persons: ");
        }

        // Create separate arrays
        double[] weights = new double[number];
        double[] heights = new double[number];
        double[] bmi = new double[number];
        String[] weightStatus = new String[number];

        // Get weight and height of each person
        for (int i = 0; i < number; i++) {

            System.out.println("\nPerson " + (i + 1));

            // Get and validate weight
            while (true) {

                System.out.print("Enter weight in kg: ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input! Enter a valid weight.");
                    scanner.next();
                    continue;
                }

                double weight = scanner.nextDouble();

                if (Double.isFinite(weight) && weight > 0) {
                    weights[i] = weight;
                    break;
                }

                System.out.println("Weight must be positive.");
            }

            // Get and validate height
            while (true) {

                System.out.print("Enter height in cm: ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input! Enter a valid height.");
                    scanner.next();
                    continue;
                }

                double height = scanner.nextDouble();

                if (Double.isFinite(height) && height > 0) {
                    heights[i] = height;
                    break;
                }

                System.out.println("Height must be positive.");
            }
        }

        // Calculate BMI and determine weight status
        for (int i = 0; i < number; i++) {

            // Convert height from centimetres to metres
            double heightInMeters = heights[i] / 100.0;

            // Calculate BMI
            bmi[i] = weights[i] / (heightInMeters * heightInMeters);

            // Round BMI to one decimal place for chart classification
            double roundedBMI = Math.round(bmi[i] * 10.0) / 10.0;

            // Determine weight status
            if (roundedBMI <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (roundedBMI <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (roundedBMI <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display BMI details
        System.out.println("\nBMI Report:");

        for (int i = 0; i < number; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.printf("Height: %.2f cm%n", heights[i]);
            System.out.printf("Weight: %.2f kg%n", weights[i]);
            System.out.printf("BMI: %.2f%n", bmi[i]);

            System.out.println("Weight Status: " + weightStatus[i]);
        }

        // Close Scanner
        scanner.close();
    }
}