package day_27_dec_2026.Assignment.Arrays_Level_2;

import java.util.Scanner;

public class LargestAndSecondLargestDigit {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declarations
        int number;
        int maxDigit = 10;
        int index = 0;

        // Create digits array
        int[] digits = new int[maxDigit];

        // Get integer input
        System.out.print("Enter an integer: ");

        // Input validation
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Enter a valid integer.");
            scanner.next();
            System.out.print("Enter an integer: ");
        }

        number = scanner.nextInt();

        // Convert number to positive long value safely
        long remainingNumber = Math.abs((long) number);

        // Extract digits and store them in the array
        do {

            // Extract last digit
            int digit = (int) (remainingNumber % 10);

            // Store digit
            digits[index] = digit;
            index++;

            // Remove last digit
            remainingNumber = remainingNumber / 10;

        } while (remainingNumber > 0);

        // Find largest and second-largest distinct digits
        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < index; i++) {

            // Check largest digit
            if (digits[i] > largest) {

                secondLargest = largest;
                largest = digits[i];

            }

            // Check second-largest distinct digit
            else if (digits[i] < largest && digits[i] > secondLargest) {

                secondLargest = digits[i];
            }
        }

        // Display largest digit
        System.out.println("\nLargest Digit: " + largest);

        // Display second-largest distinct digit
        if (secondLargest == -1) {
            System.out.println("Second-largest distinct digit does not exist.");
        } else {
            System.out.println("Second-largest Distinct Digit: " + secondLargest);
        }

        // Close Scanner
        scanner.close();
    }
}