package day_27_dec_2026.Assignment.Arrays_Level_1;


import java.util.Scanner;

public class VotingEligibility {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declaration and array creation
        int[] ages = new int[10];
        int studentCount = ages.length;

        // Get ages of all students
        for (int i = 0; i < ages.length; i++) {

            System.out.print("Enter age of student " + (i + 1) + ": ");

            // Input validation
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter a valid integer age.");
                scanner.next();
                System.out.print("Enter age of student " + (i + 1) + ": ");
            }

            // Store user input
            ages[i] = scanner.nextInt();
        }

        // Check voting eligibility
        System.out.println("\nVoting Eligibility Results:");

        for (int i = 0; i < ages.length; i++) {

            // Conditional statements
            if (ages[i] < 0) {
                System.out.println("Student " + (i + 1) + ": Invalid age");
            } else if (ages[i] >= 18) {
                System.out.println("Student " + (i + 1) + ": Can vote");
            } else {
                System.out.println("Student " + (i + 1) + ": Cannot vote");
            }
        }

        // Close Scanner
        scanner.close();
    }
}