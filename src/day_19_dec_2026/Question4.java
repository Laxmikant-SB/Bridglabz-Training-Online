package day_19_dec_2026;
public class Question4 {
    public static void main(String[] args) {
        int numbers[] = {3, 1, 3, 2, 1, 3, 4};
        boolean counted[] = new boolean[numbers.length];

        for (int i = 0; i < numbers.length; i++) {
            if (counted[i]) {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < numbers.length; j++) {

                if (numbers[i] == numbers[j]) {
                    count++;
                    counted[j] = true;
                }
            }
            System.out.println(
                    numbers[i] + " -> " + count + " player(s)"
            );
        }
    }
}

