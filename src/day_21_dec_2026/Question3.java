package day_21_dec_2026;
import java.util.Scanner;
public class Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Day: ");
        int day = sc.nextInt();
        System.out.print("Enter Month: ");
        int month = sc.nextInt();
        System.out.print("Enter Year: ");
        int year = sc.nextInt();
        int days = 31;
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            days = 30;
        }
        else if (month == 2) {
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                days = 29;
            }
            else {
                days = 28;
            }
        }
        day++;
        if (day > days) {
            day = 1;
            month++;
        }
        if (month > 12) {
            month = 1;
            year++;
        }
        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);
    }
}
