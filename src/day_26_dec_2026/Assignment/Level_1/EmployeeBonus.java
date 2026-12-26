package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;


// Class to calculate employee bonus based on years of service
public class EmployeeBonus {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare the fixed bonus percentage
        double bonusPercentage = 5.0;

        // Get employee salary
        System.out.print("Enter salary: ");
        double salary = input.nextDouble();

        // Get years of service
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Initialize bonus amount
        double bonusAmount = 0.0;

        // Check whether employee has more than 5 years of service
        if (yearsOfService > 5) {

            // Calculate 5 percent bonus
            bonusAmount = salary * bonusPercentage / 100;
        }

        // Display bonus amount
        System.out.println("Bonus amount = " + bonusAmount);

        // Close Scanner
        input.close();
    }
}