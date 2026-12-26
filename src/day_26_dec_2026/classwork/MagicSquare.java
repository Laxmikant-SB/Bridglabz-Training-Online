package day_26_dec_2026;
public class MagicSquare {
    public static void main(String[] args) {
        int[][] arr = {
                {8, 1, 6},
                {3, 5, 7},
                {4, 9, 2}
        };
        int target = arr[0][0] + arr[0][1] + arr[0][2];
        boolean isMagic = true;

        for (int i = 0; i < 3; i++) {
            int sum = 0;
            for (int j = 0; j < 3; j++) {
                sum = sum + arr[i][j];
            }
            if (sum != target) {
                isMagic = false;
                break;
            }
        }
        if (isMagic) {
            for (int j = 0; j < 3; j++) {
                int sum = 0;
                for (int i = 0; i < 3; i++) {
                    sum = sum + arr[i][j];
                }
                if (sum != target) {
                    isMagic = false;
                    break;
                }
            }
        }
        if (isMagic) {
            int diagonal1 = 0;
            int diagonal2 = 0;
            for (int i = 0; i < 3; i++) {
                diagonal1 += arr[i][i];
                diagonal2 += arr[i][2 - i];
            }
            if (diagonal1 != target || diagonal2 != target) {
                isMagic = false;
            }
        }
        if (isMagic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Magic Square Check: Invalid");
        }
    }
}
