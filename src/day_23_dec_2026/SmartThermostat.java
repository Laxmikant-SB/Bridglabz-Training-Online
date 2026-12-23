package day_23_dec_2026;
import java.util.Scanner;
public class SmartThermostat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Season (Summer/Winter): ");
        String season = sc.next();

        System.out.print("Enter Temperature: ");
        double temperature = sc.nextDouble();

        if (season.equals("Summer")) {
            if (temperature > 30) {
                System.out.println("Energy Mode: Cooling");
            } else {
                System.out.println("Energy Mode: Eco");
            }
        } else if (season.equals("Winter")) {
            if (temperature < 15) {
                System.out.println("Energy Mode: Heating");
            } else {
                System.out.println("Energy Mode: Eco");
            }
        } else {
            System.out.println("Invalid Season");
        }
    }
}
