package day_27_dec_2026.Assignment.Arrays_Level_2;

import java.util.Scanner;

public class StudentGradeCalculatorTwoDArray {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Get number of students
        int number;

        System.out.print("Enter number of students: ");

        // Input validation
        while (true) {

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter a positive integer.");
                scanner.next();
                System.out.print("Enter number of students: ");
                continue;
            }

            number = scanner.nextInt();

            if (number > 0) {
                break;
            }

            System.out.println("Number of students must be greater than zero.");
            System.out.print("Enter number of students: ");
        }

        // Create 2D array for three subject marks
        double[][] marks = new double[number][3];

        // Create arrays for percentages and grades
        double[] percentages = new double[number];
        String[] grades = new String[number];

        // Get subject marks for all students
        for (int i = 0; i < marks.length; i++) {

            System.out.println("\nStudent " + (i + 1));

            // Get Physics marks
            while (true) {

                System.out.print("Enter Physics marks (0-100): ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input! Enter valid marks.");
                    scanner.next();
                    continue;
                }

                double inputMarks = scanner.nextDouble();

                if (Double.isFinite(inputMarks)
                        && inputMarks >= 0 && inputMarks <= 100) {

                    marks[i][0] = inputMarks;
                    break;
                }

                System.out.println("Marks must be between 0 and 100.");
            }

            // Get Chemistry marks
            while (true) {

                System.out.print("Enter Chemistry marks (0-100): ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input! Enter valid marks.");
                    scanner.next();
                    continue;
                }

                double inputMarks = scanner.nextDouble();

                if (Double.isFinite(inputMarks)
                        && inputMarks >= 0 && inputMarks <= 100) {

                    marks[i][1] = inputMarks;
                    break;
                }

                System.out.println("Marks must be between 0 and 100.");
            }

            // Get Mathematics marks
            while (true) {

                System.out.print("Enter Mathematics marks (0-100): ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input! Enter valid marks.");
                    scanner.next();
                    continue;
                }

                double inputMarks = scanner.nextDouble();

                if (Double.isFinite(inputMarks)
                        && inputMarks >= 0 && inputMarks <= 100) {

                    marks[i][2] = inputMarks;
                    break;
                }

                System.out.println("Marks must be between 0 and 100.");
            }
        }

        // Calculate percentages and grades
        for (int i = 0; i < marks.length; i++) {

            // Calculate total marks using 2D array
            double totalMarks = 0.0;

            for (int j = 0; j < marks[i].length; j++) {
                totalMarks += marks[i][j];
            }

            // Calculate percentage
            percentages[i] = totalMarks / marks[i].length;

            // Determine grade
            if (percentages[i] >= 80) {
                grades[i] = "A";
            } else if (percentages[i] >= 70) {
                grades[i] = "B";
            } else if (percentages[i] >= 60) {
                grades[i] = "C";
            } else if (percentages[i] >= 50) {
                grades[i] = "D";
            } else if (percentages[i] >= 40) {
                grades[i] = "E";
            } else {
                grades[i] = "R";
            }
        }

        // Display student grade report
        System.out.println("\nStudent Grade Report:");

        for (int i = 0; i < marks.length; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.printf("Physics: %.2f%n", marks[i][0]);
            System.out.printf("Chemistry: %.2f%n", marks[i][1]);
            System.out.printf("Mathematics: %.2f%n", marks[i][2]);

            System.out.printf("Percentage: %.2f%%%n", percentages[i]);

            System.out.println("Grade: " + grades[i]);
        }

        // Close Scanner
        scanner.close();
    }
}