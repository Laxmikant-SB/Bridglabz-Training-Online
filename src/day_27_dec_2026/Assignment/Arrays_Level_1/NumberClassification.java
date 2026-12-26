package day_27_dec_2026.Assignment.Arrays_Level_1;

import java.util.Scanner;

public class NumberClassification {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declaration and array creation
        int[] numbers = new int[5];

        // Get five numbers from the user
        for (int i = 0; i < numbers.length; i++) {

            System.out.print("Enter number " + (i + 1) + ": ");

            // Input validation
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter an integer.");
                scanner.next();
                System.out.print("Enter number " + (i + 1) + ": ");
            }

            // Store input
            numbers[i] = scanner.nextInt();
        }

        // Classify each number
        System.out.println("\nNumber Classification:");

        for (int i = 0; i < numbers.length; i++) {

            // Conditional statements
            if (numbers[i] > 0) {

                if (numbers[i] % 2 == 0) {
                    System.out.println(numbers[i] + " is Positive and Even");
                } else {
                    System.out.println(numbers[i] + " is Positive and Odd");
                }

            } else if (numbers[i] < 0) {

                System.out.println(numbers[i] + " is Negative");

            } else {

                System.out.println(numbers[i] + " is Zero");
            }
        }

        // Compare first and last array elements
        int firstElement = numbers[0];
        int lastElement = numbers[numbers.length - 1];

        System.out.println("\nFirst Element: " + firstElement);
        System.out.println("Last Element: " + lastElement);

        // Conditional comparison
        if (firstElement == lastElement) {
            System.out.println("First and last elements are Equal");
        } else if (firstElement > lastElement) {
            System.out.println("First element is Greater");
        } else {
            System.out.println("First element is Less");
        }

        // Close Scanner
        scanner.close();
    }
}