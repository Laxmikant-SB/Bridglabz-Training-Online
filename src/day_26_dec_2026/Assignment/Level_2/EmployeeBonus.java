package day_26_dec_2026.Assignment.Level_2;

import java.util.Scanner;

// Class to calculate employee bonus
class EmployeeBonus {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Define fixed bonus percentage
        double bonusPercentage = 5.0;
        int minimumServiceYears = 5;

        // Get employee salary and years of service
        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Calculate bonus based on years of service
        double bonusAmount = 0.0;

        if (salary >= 0 && yearsOfService > minimumServiceYears) {
            bonusAmount = salary * bonusPercentage / 100;
        }

        // Display bonus amount
        System.out.println("Employee bonus amount: " + bonusAmount);

        // Close Scanner
        input.close();
    }
}
