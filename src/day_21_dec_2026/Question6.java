package day_21_dec_2026;
import java.util.Scanner;
public class Question6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of bread loaves: ");
        int loaves = sc.nextInt();
        System.out.print("Enter number of butter buns: ");
        int buns = sc.nextInt();
        double breadPrice = 40;
        double bunPrice = 15;
        double bagFee = 5;
        double breadTotal = loaves * breadPrice;
        double bunTotal = buns * bunPrice;
        double total = breadTotal + bunTotal + bagFee;
        System.out.printf("Bread Loaves (%d x Rs 40.00): Rs %.2f%n",
                loaves, breadTotal);
        System.out.printf("Butter Buns (%d x Rs 15.00): Rs %.2f%n",
                buns, bunTotal);
        System.out.printf("Carry Bag Fee: Rs %.2f%n", bagFee);
        System.out.printf("Total Payable: Rs %.2f%n", total);
    }
}

