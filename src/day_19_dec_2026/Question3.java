package day_19_dec_2026;

public class Question3 {
    public static void main(String[] args) {
        int marks[][] = {
                {80, 70, 90},
                {60, 80, 70},
                {100, 90, 80}
        };
        for (int i = 0; i < 3; i++) {
            int sum = 0;
            for (int j = 0; j < 3; j++) {
                sum = sum + marks[i][j];
            }
            double average = sum / 3.0;
            System.out.printf(
                    "Student %d Avg: %.2f%n",
                    i + 1, average
            );
        }
        for (int j = 0; j < 3; j++) {

            int sum = 0;

            for (int i = 0; i < 3; i++) {
                sum = sum + marks[i][j];
            }

            double average = sum / 3.0;

            System.out.printf(
                    "Subject %d Avg: %.2f%n",
                    j + 1, average
            );
        }
    }
}
