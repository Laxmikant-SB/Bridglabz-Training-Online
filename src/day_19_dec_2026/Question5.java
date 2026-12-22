package day_19_dec_2026;
public class Question5 {
    public static void main(String[] args) {
        int numbers[] = {1, 2, 4, 5, 6};
        int n = numbers.length + 1;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int i = 0; i < numbers.length; i++) {
            actualSum = actualSum + numbers[i];
        }

        int missingNumber = expectedSum - actualSum;

        System.out.println("Missing Seal Number: " + missingNumber);
    }
}

