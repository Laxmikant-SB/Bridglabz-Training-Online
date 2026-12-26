package day_26_dec_2026.Assignment.Level_3;

import java.util.Scanner;

// Class to check leap year using multiple if-else statements
class LeapYear {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get year from user
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // Check whether year is valid
        if (year >= 1582) {
            // Check divisibility by 400
            if (year % 400 == 0) {
                System.out.println(year + " is a Leap Year.");
            }
            // Check divisibility by 100
            else if (year % 100 == 0) {
                System.out.println(year + " is not a Leap Year.");
            }
            // Check divisibility by 4
            else if (year % 4 == 0) {
                System.out.println(year + " is a Leap Year.");
            }
            else {
                System.out.println(year + " is not a Leap Year.");
            }
        } else {
            System.out.println("Year must be 1582 or later.");
        }

        // Close Scanner
        input.close();
    }
}
