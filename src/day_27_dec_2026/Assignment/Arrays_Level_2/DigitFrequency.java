package day_27_dec_2026.Assignment.Arrays_Level_2;

import java.util.Scanner;

public class DigitFrequency {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declaration
        long number;

        // Get integer input
        System.out.print("Enter an integer: ");

        // Input validation
        while (!scanner.hasNextLong()) {
            System.out.println("Invalid input! Enter a valid integer.");
            scanner.next();
            System.out.print("Enter an integer: ");
        }

        number = scanner.nextLong();

        // Convert number to String to count digits safely
        String numberText = String.valueOf(number);

        // Calculate digit count
        int digitCount = numberText.length();

        if (number < 0) {
            digitCount--;
        }

        // Create digits array
        int[] digits = new int[digitCount];

        // Create frequency array of size 10
        int[] frequency = new int[10];

        // Determine starting position
        int startIndex = number < 0 ? 1 : 0;

        // Extract digits and store them
        for (int i = 0; i < digitCount; i++) {

            // Convert character into integer digit
            digits[i] = numberText.charAt(startIndex + i) - '0';
        }

        // Calculate frequency of each digit
        for (int i = 0; i < digits.length; i++) {

            // Increase frequency of corresponding digit
            frequency[digits[i]]++;
        }

        // Display extracted digits
        System.out.println("\nExtracted Digits:");

        for (int i = 0; i < digits.length; i++) {
            System.out.print(digits[i] + " ");
        }

        // Display frequency of each digit
        System.out.println("\n\nDigit Frequency:");

        for (int i = 0; i < frequency.length; i++) {

            // Display only digits that occur
            if (frequency[i] > 0) {

                String occurrenceText = frequency[i] == 1
                        ? " time."
                        : " times.";

                System.out.println(
                        i + " occurs " + frequency[i] + occurrenceText
                );
            }
        }

        // Close Scanner
        scanner.close();
    }
}