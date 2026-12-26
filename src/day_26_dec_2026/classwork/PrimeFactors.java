package day_26_dec_2026;
import java.util.ArrayList;

public class PrimeFactors {
    public static void main(String[] args) {

        int n = 360;

        ArrayList<Integer> factors = new ArrayList<>();

        for (int i = 2; i <= n; i++) {

            while (n % i == 0) {
                factors.add(i);
                n = n / i;
            }
        }
        System.out.println("Prime factors are:" + factors);
    }
}