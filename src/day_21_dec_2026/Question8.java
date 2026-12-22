package day_21_dec_2026;
import java.util.Scanner;
public class Question8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total eggs: ");
        int eggs = sc.nextInt();

        int trays = eggs / 12;

        int leftover = eggs % 12;

        System.out.println("Total Eggs: " + eggs);
        System.out.println("Full Trays (12): " + trays);
        System.out.println("Leftover Eggs: " + leftover);

    }
}
