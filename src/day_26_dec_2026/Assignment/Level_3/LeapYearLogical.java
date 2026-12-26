package day_26_dec_2026.Assignment.Level_3;

import java.util.Scanner;

// Class to check leap year using a single logical condition
class LeapYearLogical {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get year from user
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // Check leap year using logical AND and OR
        if (year >= 1582 && (year % 400 == 0 ||
            (year % 4 == 0 && year % 100 != 0))) {
            System.out.println(year + " is a Leap Year.");
        } else if (year >= 1582) {
            System.out.println(year + " is not a Leap Year.");
        } else {
            System.out.println("Year must be 1582 or later.");
        }

        // Close Scanner
        input.close();
    }
}
