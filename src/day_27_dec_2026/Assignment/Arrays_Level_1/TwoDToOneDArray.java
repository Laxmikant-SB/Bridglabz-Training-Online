package day_27_dec_2026.Assignment.Arrays_Level_1;

import java.util.Scanner;

public class TwoDToOneDArray {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declaration
        int rows;
        int columns;

        // Get number of rows
        System.out.print("Enter number of rows: ");

        // Input validation
        while (true) {

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter an integer.");
                scanner.next();
                System.out.print("Enter number of rows: ");
                continue;
            }

            rows = scanner.nextInt();

            if (rows > 0) {
                break;
            }

            System.out.println("Rows must be greater than zero.");
            System.out.print("Enter number of rows: ");
        }

        // Get number of columns
        System.out.print("Enter number of columns: ");

        // Input validation
        while (true) {

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter an integer.");
                scanner.next();
                System.out.print("Enter number of columns: ");
                continue;
            }

            columns = scanner.nextInt();

            if (columns > 0 && (long) rows * columns <= Integer.MAX_VALUE) {
                break;
            }

            System.out.println("Enter a valid positive column count.");
            System.out.print("Enter number of columns: ");
        }

        // Create 2D matrix
        int[][] matrix = new int[rows][columns];

        // Get matrix elements
        System.out.println("\nEnter Matrix Elements:");

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                System.out.print("Enter element [" + i + "][" + j + "]: ");

                // Input validation
                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Enter an integer.");
                    scanner.next();
                    System.out.print("Enter element [" + i + "][" + j + "]: ");
                }

                // Store matrix element
                matrix[i][j] = scanner.nextInt();
            }
        }

        // Create 1D array
        int[] oneDArray = new int[rows * columns];

        // Copy 2D array elements into 1D array
        int index = 0;

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                oneDArray[index] = matrix[i][j];
                index++;
            }
        }

        // Display 1D array
        System.out.println("\nOne-Dimensional Array:");

        for (int i = 0; i < oneDArray.length; i++) {
            System.out.print(oneDArray[i] + " ");
        }

        System.out.println();

        // Close Scanner
        scanner.close();
    }
}