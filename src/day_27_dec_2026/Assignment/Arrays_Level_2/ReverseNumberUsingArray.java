package day_27_dec_2026.Assignment.Arrays_Level_2;

import java.util.Scanner;

public class ReverseNumberUsingArray {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declaration
        long number;
        boolean isNegative;

        // Get integer input
        System.out.print("Enter a number: ");

        // Input validation
        while (!scanner.hasNextLong()) {
            System.out.println("Invalid input! Enter a valid integer.");
            scanner.next();
            System.out.print("Enter a number: ");
        }

        number = scanner.nextLong();

        // Check whether the number is negative
        isNegative = number < 0;

        // Convert number into String to safely handle Long.MIN_VALUE
        String numberText = String.valueOf(number);

        // Calculate digit count
        int digitCount = numberText.length();

        if (isNegative) {
            digitCount--;
        }

        // Create arrays to store original and reversed digits
        int[] digits = new int[digitCount];
        int[] reversedDigits = new int[digitCount];

        // Extract digits and store them in the original array
        int startIndex = isNegative ? 1 : 0;

        for (int i = 0; i < digitCount; i++) {

            digits[i] = numberText.charAt(startIndex + i) - '0';
        }

        // Store digits in reverse order
        for (int i = 0; i < digits.length; i++) {

            reversedDigits[i] = digits[digits.length - 1 - i];
        }

        // Display original digits
        System.out.println("\nOriginal Digits:");

        for (int i = 0; i < digits.length; i++) {
            System.out.print(digits[i] + " ");
        }

        // Display reversed digits
        System.out.println("\n\nReversed Digits:");

        for (int i = 0; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i] + " ");
        }

        // Display reversed number
        System.out.println("\n");

        if (isNegative) {
            System.out.print("-");
        }

        for (int i = 0; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i]);
        }

        System.out.println();

        // Close Scanner
        scanner.close();
    }
}