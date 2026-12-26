package day_27_dec_2026.Assignment.Arrays_Level_2;

import java.util.Scanner;

public class YoungestAndTallestFriend {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declarations and array creation
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        // Get age and height of all friends
        for (int i = 0; i < names.length; i++) {

            System.out.println("\nEnter details of " + names[i]);

            // Get and validate age
            while (true) {

                System.out.print("Enter age: ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Enter an integer age.");
                    scanner.next();
                    continue;
                }

                int age = scanner.nextInt();

                if (age > 0) {
                    ages[i] = age;
                    break;
                }

                System.out.println("Age must be greater than zero.");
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

                System.out.println("Height must be a positive valid number.");
            }
        }

        // Find youngest and tallest friend
        int youngestIndex = 0;
        int tallestIndex = 0;

        for (int i = 1; i < names.length; i++) {

            // Find youngest friend
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }

            // Find tallest friend
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        // Display youngest friend
        System.out.println("\nYoungest Friend:");

        System.out.println("Name: " + names[youngestIndex]);
        System.out.println("Age: " + ages[youngestIndex]);

        // Display tallest friend
        System.out.println("\nTallest Friend:");

        System.out.println("Name: " + names[tallestIndex]);
        System.out.printf("Height: %.2f cm%n", heights[tallestIndex]);

        // Close Scanner
        scanner.close();
    }
}