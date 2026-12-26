
package day_26_dec_2026.Assignment.Level_3;

// Class to find the day of the week using Gregorian calendar formula
class DayOfWeek {
    public static void main(String[] args) {

        // Check whether three command-line arguments are provided
        if (args.length != 3) {
            System.out.println("Usage: java DayOfWeek <month> <day> <year>");
            return;
        }

        try {
            // Get month, day and year from command-line arguments
            int month = Integer.parseInt(args[0]);
            int day = Integer.parseInt(args[1]);
            int year = Integer.parseInt(args[2]);

            // Validate year and month
            if (year < 1582 || month < 1 || month > 12) {
                System.out.println("Invalid date.");
                return;
            }

            // Check whether the year is a leap year
            boolean isLeapYear = (year % 400 == 0) ||
                    (year % 4 == 0 && year % 100 != 0);

            // Define days in each month
            int daysInMonth;

            if (month == 2) {
                daysInMonth = isLeapYear ? 29 : 28;
            } else if (month == 4 || month == 6 ||
                    month == 9 || month == 11) {
                daysInMonth = 30;
            } else {
                daysInMonth = 31;
            }

            // Validate day
            if (day < 1 || day > daysInMonth) {
                System.out.println("Invalid date.");
                return;
            }

            // Calculate adjusted year using the given formula
            int year0 = year - (14 - month) / 12;

            // Calculate year component
            int x = year0 + year0 / 4 - year0 / 100 + year0 / 400;

            // Calculate adjusted month using the given formula
            int month0 = month + 12 * ((14 - month) / 12) - 2;

            // Calculate day of the week using the given formula
            int dayOfWeek = (day + x + (31 * month0) / 12) % 7;

            // Display the day number
            System.out.println("Day of the week: " + dayOfWeek);

        } catch (NumberFormatException e) {
            // Handle invalid command-line arguments
            System.out.println("Please enter valid integer arguments.");
        }
    }
}
