package day_23_dec_2026;
import java.util.Scanner;
public class HotelBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Room Type (S/D/U): ");
        char room = sc.next().charAt(0);

        System.out.print("Enter Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast (true/false): ");
        boolean breakfast = sc.nextBoolean();


        double rate = 0;

        if (room == 'S') {
            rate = 2500;
        } else if (room == 'D') {
            rate = 4000;
        } else if (room == 'U') {
            rate = 7000;
        } else {
            System.out.println("Invalid Room Type");
            return;
        }

        if (peak) {
            rate = rate + (rate * 25 / 100);
        }
        if (weekend) {
            rate = rate + 500;
        }
        if (breakfast) {
            rate = rate + 350;
        }
        double total = rate * nights;

        System.out.println("Nightly Rate:" + rate);
        System.out.println("Total Bill:" +total);
    }
}
