
package day_26_dec_2026.Assignment.Level_3;

import java.util.Scanner;

// Class to calculate BMI and determine weight status
class BMICalculator {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get weight and height from user
        System.out.print("Enter weight in kg: ");
        double weight = input.nextDouble();

        System.out.print("Enter height in cm: ");
        double heightInCm = input.nextDouble();

        // Convert height from centimeters to meters
        double heightInMeters = heightInCm / 100.0;

        // Validate user inputs
        if (weight <= 0 || heightInCm <= 0) {
            System.out.println("Weight and height must be positive.");
        } else {
            // Calculate BMI
            double bmi = weight / (heightInMeters * heightInMeters);

            // Initialize weight status
            String weightStatus;

            // Determine weight status according to the PDF
            if (bmi <= 18.4) {
                weightStatus = "Underweight";
            } else if (bmi < 25.0) {
                weightStatus = "Normal";
            } else if (bmi < 40.0) {
                weightStatus = "Overweight";
            } else {
                weightStatus = "Obese";
            }

            // Display BMI and weight status
            System.out.printf("BMI: %.2f%n", bmi);
            System.out.println("Weight Status: " + weightStatus);
        }

        // Close Scanner
        input.close();
    }
}
