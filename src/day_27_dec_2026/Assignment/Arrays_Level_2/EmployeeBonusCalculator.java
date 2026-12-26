package day_27_dec_2026.Assignment.Arrays_Level_2;

import java.util.Scanner;

public class EmployeeBonusCalculator {

    public static void main(String[] args) {

        // Scanner creation
        Scanner scanner = new Scanner(System.in);

        // Variable declarations and array creation
        int employeeCount = 10;

        double[] salaries = new double[employeeCount];
        int[] yearsOfService = new int[employeeCount];
        double[] bonuses = new double[employeeCount];
        double[] newSalaries = new double[employeeCount];

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Get employee details
        for (int i = 0; i < employeeCount; i++) {

            System.out.println("\nEmployee " + (i + 1));

            // Get and validate salary
            while (true) {

                System.out.print("Enter salary: ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input! Enter a valid salary.");
                    scanner.next();
                    continue;
                }

                double salary = scanner.nextDouble();

                if (Double.isFinite(salary) && salary > 0) {
                    salaries[i] = salary;
                    break;
                }

                System.out.println("Salary must be a positive valid number.");
            }

            // Get and validate years of service
            while (true) {

                System.out.print("Enter years of service: ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Enter an integer.");
                    scanner.next();
                    continue;
                }

                int years = scanner.nextInt();

                if (years >= 0) {
                    yearsOfService[i] = years;
                    break;
                }

                System.out.println("Years of service cannot be negative.");
            }
        }

        // Calculate bonus and new salary
        for (int i = 0; i < employeeCount; i++) {

            double bonusPercentage;

            // Apply bonus percentage based on service years
            if (yearsOfService[i] > 5) {
                bonusPercentage = 5.0;
            } else {
                bonusPercentage = 2.0;
            }

            // Calculate bonus and new salary
            bonuses[i] = salaries[i] * bonusPercentage / 100.0;
            newSalaries[i] = salaries[i] + bonuses[i];

            // Calculate total amounts
            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }

        // Display employee details
        System.out.println("\nEmployee Bonus Details:");

        for (int i = 0; i < employeeCount; i++) {

            System.out.printf(
                    "Employee %d | Old Salary: %.2f | Service: %d years | Bonus: %.2f | New Salary: %.2f%n",
                    i + 1,
                    salaries[i],
                    yearsOfService[i],
                    bonuses[i],
                    newSalaries[i]
            );
        }

        // Display final totals
        System.out.println("\nTotal Summary:");

        System.out.printf("Total Old Salary: %.2f%n", totalOldSalary);
        System.out.printf("Total Bonus Payout: %.2f%n", totalBonus);
        System.out.printf("Total New Salary: %.2f%n", totalNewSalary);

        // Close Scanner
        scanner.close();
    }
}