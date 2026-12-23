package day_22_dec_2026;

public class Question1 {
    public static void main(String[] args) {
        int num = 9474;
        int original = num;
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum = sum + (digit * digit * digit);
            num = num / 10;
        }

        if (sum == original) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Regular");
        }
    }
}
