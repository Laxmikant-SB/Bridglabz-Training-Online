package day_27_dec_2026.Assignment.Arrays_Level_2;

import java.util.Scanner;

public class BMICalculatorTwoDArray {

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

        // Create 2D array for weight, height and BMI
        double[][] personData = new double[number][3];

        // Create String array for weight status
        String[] weightStatus = new String[number];

        // Get person details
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
                    personData[i][0] = weight;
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
                    personData[i][1] = height;
                    break;
                }

                System.out.println("Height must be positive.");
            }
        }

        // Calculate BMI and determine weight status
        for (int i = 0; i < personData.length; i++) {

            // Convert height to metres
            double heightInMeters = personData[i][1] / 100.0;

            // Calculate and store BMI
            personData[i][2] = personData[i][0]
                    / (heightInMeters * heightInMeters);

            // Round BMI to one decimal place for chart classification
            double roundedBMI = Math.round(personData[i][2] * 10.0) / 10.0;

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

        // Display BMI report
        System.out.println("\nBMI Report:");

        for (int i = 0; i < personData.length; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.printf("Height: %.2f cm%n", personData[i][1]);
            System.out.printf("Weight: %.2f kg%n", personData[i][0]);
            System.out.printf("BMI: %.2f%n", personData[i][2]);

            System.out.println("Weight Status: " + weightStatus[i]);
        }

        // Close Scanner
        scanner.close();
    }
}