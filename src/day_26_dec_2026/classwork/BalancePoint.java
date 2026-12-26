package day_26_dec_2026;
public class BalancePoint {
    public static void main(String[] args) {
        int[] arr = {1, 7, 3, 6, 5, 6};
        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            total = total + arr[i];
        }


        int leftSum = 0;
        boolean found = false;


        for (int i = 0; i < arr.length; i++) {
            int rightSum = total - leftSum - arr[i];
            if (leftSum == rightSum) {
                System.out.println("Index " + (i + 1));
                System.out.println("Weight:" + arr[i]);
                found = true;
                break;
            }
            leftSum = leftSum + arr[i];
        }
        if (!found) {
            System.out.println("No Balance Point");
        }
    }
}
