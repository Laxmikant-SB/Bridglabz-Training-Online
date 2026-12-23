package day_22_dec_2026;

public class Question4 {
    public static void main(String[] args) {
        int arr[][] = {
                {10, 20, 30},
                {40, 50, 60},
                {70, 80, 90}
        };
        int primary = 0;
        int secondary = 0;
        for (int i = 0; i < 3; i++) {
            primary = primary + arr[i][i];
            secondary = secondary + arr[i][2 - i];
        }
        System.out.println(primary);
        System.out.println(secondary);
    }
}
