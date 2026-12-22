package day_21_dec_2026;
import java.util.Scanner;
public class Question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Hour: ");
        int hour = sc.nextInt();
        System.out.print("Enter Minute: ");
        int minute = sc.nextInt();
        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;
        double angle = Math.abs(hourAngle - minuteAngle);
        if (angle > 180) {
            angle = 360 - angle;
        }
        System.out.println("Smaller Hand Angle: " + angle + " degrees");
    }
}
