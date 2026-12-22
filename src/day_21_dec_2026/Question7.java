package day_21_dec_2026;
import java.util.Scanner;
public class Question7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total distance: ");
        double distance = sc.nextDouble();
        System.out.print("Enter car mileage: ");
        double mileage = sc.nextDouble();
        System.out.print("Enter petrol price: ");
        double petrolPrice = sc.nextDouble();
        System.out.print("Enter number of friends: ");
        int friends = sc.nextInt();
        double petrol = distance / mileage;
        double totalCost = petrol * petrolPrice;
        double share = totalCost / friends;
        System.out.printf("Fuel Needed: %.2f L%n", petrol);
        System.out.printf("Total Fuel Cost: Rs %.2f%n", totalCost);
        System.out.printf("Share Per Head: Rs %.2f%n", share);
    }
}

