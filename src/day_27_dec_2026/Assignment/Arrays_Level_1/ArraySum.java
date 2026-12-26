package day_27_dec_2026.Assignment.Arrays_Level_1;

import java.util.Scanner;

public class ArraySum {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declaration and array creation
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        // Accept numbers until stopping condition is reached
        while (true) {

            // Check maximum array capacity
            if (index == numbers.length) {
                System.out.println("\nArray capacity reached!");
                break;
            }

            System.out.print("Enter a positive number (0 or negative to stop): ");

            // Input validation
            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid input! Enter a valid number.");
                scanner.next();
                continue;
            }

            // Store user input temporarily
            double inputNumber = scanner.nextDouble();

            // Check stopping condition
            if (inputNumber <= 0) {
                System.out.println("Input stopped.");
                break;
            }

            // Store valid number in array
            numbers[index] = inputNumber;
            index++;
        }

        // Calculate sum using a for loop
        for (int i = 0; i < index; i++) {
            total += numbers[i];
        }

        // Display stored numbers
        System.out.println("\nStored Numbers:");

        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
        }

        // Display total
        System.out.println("Total Sum: " + total);

        // Display number of stored elements
        System.out.println("Total Numbers Stored: " + index);

        // Close Scanner
        scanner.close();
    }
}