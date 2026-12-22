package day_21_dec_2026;
import java.util.Scanner;
public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().charAt(0);
        System.out.print("Enter Weight: ");
        double weight = sc.nextDouble();
        System.out.print("Is Hazardous? (yes/no): ");
        String hazardous = sc.next();
        System.out.print("Is Priority? (yes/no): ");
        String priority = sc.next();
        double rate = 0;
        if (zone == 'N' || zone == 'n') {
            rate = 12;
        }
        else if (zone == 'S' || zone == 's') {
            rate = 15;
        }
        else if (zone == 'E' || zone == 'e') {
            rate = 18;
        }
        else if (zone == 'W' || zone == 'w') {
            rate = 14;
        }
        double base = weight * rate;
        double heavyFee = 0;
        if (weight > 50) {
            heavyFee = base * 0.10;
        }
        double hazardFee = 0;
        if (hazardous.equalsIgnoreCase("yes")) {
            hazardFee = 500;
        }
        double total = base + heavyFee + hazardFee;
        if (priority.equalsIgnoreCase("yes")) {
            total = total * 1.25;
        }
        System.out.printf("Zone Base Charge : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%)  : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee: Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total   : Rs %.2f%n", total);
    }
}
