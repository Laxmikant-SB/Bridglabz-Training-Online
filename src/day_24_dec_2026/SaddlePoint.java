package day_24_dec_2026;
import java.util.Scanner;
public class SaddlePoint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("size: ");
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        System.out.println("Enter matrix elements:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean found = false;
        for (int i = 0; i < n; i++) {
            int min = arr[i][0];
            int col = 0;
            for (int j = 1; j < n; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    col = j;
                }
            }
            boolean isMax = true;
            for (int k = 0; k < n; k++) {
                if (arr[k][col] > min) {
                    isMax = false;
                    break;
                }
            }
            if (isMax) {
                System.out.println(min );
                System.out.println(i + 1 );
                System.out.println(col + 1);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point");
        }
    }
}
