package day_27_dec_2026.Assignment.Arrays_Level_2;

import java.util.Scanner;

public class StudentGradeCalculator {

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

        // Create subject marks arrays
        double[] physicsMarks = new double[number];
        double[] chemistryMarks = new double[number];
        double[] mathematicsMarks = new double[number];

        // Create percentage and grade arrays
        double[] percentages = new double[number];
        String[] grades = new String[number];

        // Get marks of all students
        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));

            // Get and validate Physics marks
            while (true) {

                System.out.print("Enter Physics marks (0-100): ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input! Enter valid marks.");
                    scanner.next();
                    continue;
                }

                double marks = scanner.nextDouble();

                if (Double.isFinite(marks) && marks >= 0 && marks <= 100) {
                    physicsMarks[i] = marks;
                    break;
                }

                System.out.println("Marks must be between 0 and 100.");
            }

            // Get and validate Chemistry marks
            while (true) {

                System.out.print("Enter Chemistry marks (0-100): ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input! Enter valid marks.");
                    scanner.next();
                    continue;
                }

                double marks = scanner.nextDouble();

                if (Double.isFinite(marks) && marks >= 0 && marks <= 100) {
                    chemistryMarks[i] = marks;
                    break;
                }

                System.out.println("Marks must be between 0 and 100.");
            }

            // Get and validate Mathematics marks
            while (true) {

                System.out.print("Enter Mathematics marks (0-100): ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input! Enter valid marks.");
                    scanner.next();
                    continue;
                }

                double marks = scanner.nextDouble();

                if (Double.isFinite(marks) && marks >= 0 && marks <= 100) {
                    mathematicsMarks[i] = marks;
                    break;
                }

                System.out.println("Marks must be between 0 and 100.");
            }
        }

        // Calculate percentages and grades
        for (int i = 0; i < number; i++) {

            // Calculate total marks
            double totalMarks = physicsMarks[i]
                    + chemistryMarks[i]
                    + mathematicsMarks[i];

            // Calculate percentage
            percentages[i] = totalMarks / 3.0;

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

        // Display student results
        System.out.println("\nStudent Grade Report:");

        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.printf("Physics: %.2f%n", physicsMarks[i]);
            System.out.printf("Chemistry: %.2f%n", chemistryMarks[i]);
            System.out.printf("Mathematics: %.2f%n", mathematicsMarks[i]);

            System.out.printf("Percentage: %.2f%%%n", percentages[i]);

            System.out.println("Grade: " + grades[i]);
        }

        // Close Scanner
        scanner.close();
    }
}