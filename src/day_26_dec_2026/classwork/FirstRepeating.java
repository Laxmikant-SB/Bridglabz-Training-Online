package day_26_dec_2026;
import java.util.HashSet;
public class FirstRepeating {
    public static void main(String[] args) {
        int[] arr = {4, 7, 2, 7, 9, 2, 5};
        HashSet<Integer> set = new HashSet<>();

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (set.contains(arr[i])) {
                System.out.println("First Repeat Found:" + arr[i] );
                System.out.println("Index: " + (i + 1) );

                found = true;
                break;
            }
            set.add(arr[i]);
        }

        if (!found) {
            System.out.println("No Repeating Element");
        }
    }
}
