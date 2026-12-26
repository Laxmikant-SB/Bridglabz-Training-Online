
package day_26_dec_2026.Assignment.Level_3;

import java.util.Scanner;

// Class to calculate percentage and grade
class GradeCalculator {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Define fixed values
        int maximumMarks = 100;
        int totalSubjects = 3;

        // Get marks for three subjects
        System.out.print("Enter Physics marks: ");
        double physics = input.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = input.nextDouble();

        System.out.print("Enter Mathematics marks: ");
        double maths = input.nextDouble();

        // Calculate total marks and percentage
        double totalMarks = physics + chemistry + maths;
        double maximumTotalMarks = maximumMarks * totalSubjects;
        double percentage = (totalMarks / maximumTotalMarks) * 100;

        // Initialize grade and remarks
        String grade;
        String remarks;

        // Validate marks
        if (physics < 0 || physics > maximumMarks ||
                chemistry < 0 || chemistry > maximumMarks ||
                maths < 0 || maths > maximumMarks) {

            System.out.println("Invalid marks. Enter marks between 0 and 100.");

        } else {
            // Determine grade according to the given PDF
            if (percentage >= 80) {
                grade = "A";
                remarks = "Level 4, above agency-normalized standards";
            } else if (percentage >= 70) {
                grade = "B";
                remarks = "Level 3, at agency-normalized standards";
            } else if (percentage >= 60) {
                grade = "C";
                remarks = "Level 2, below but approaching agency-normalized standards";
            } else if (percentage >= 50) {
                grade = "D";
                remarks = "Level 1, well below agency-normalized standards";
            } else if (percentage >= 40) {
                grade = "E";
                remarks = "Level 1-, too below agency-normalized standards";
            } else {
                grade = "R";
                remarks = "Remedial standards";
            }

            // Display percentage, grade and remarks
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);
            System.out.println("Remarks: " + remarks);
        }

        // Close Scanner
        input.close();
    }
}
