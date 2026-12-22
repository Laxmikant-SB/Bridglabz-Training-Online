package day_19_dec_2026;
public class Question1 {
    public static void main(String[] args) {
        int units[] = {180, 220, 195, 310, 275, 200};

        int sum = 0;
        int max = units[0];
        int peakMonth = 1;

        for (int i = 0; i < units.length; i++) {
            sum = sum + units[i];
            if (units[i] > max) {
                max = units[i];
                peakMonth = i + 1;
            }
        }

        double average = (double) sum / units.length;

        int count = 0;
        for (int i = 0; i < units.length; i++) {
            if (units[i] > average) {
                count++;
            }
        }

        System.out.printf("6-Month Average: %.2f units%n", average);
        System.out.println("Peak Month: Month " + peakMonth +
                " (" + max + " units)");
        System.out.println("Above-Average Months: " + count);
    }
}

