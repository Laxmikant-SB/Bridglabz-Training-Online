package day_19_dec_2026;
public class Question2 {
    public static void main(String[] args) {
        int readings[] = {4, -15, 6, 9, 7, 11};
        boolean spikeFound = false;

        for (int i = 0; i < readings.length; i++) {
            if (readings[i] < -10) {
                System.out.println("Skipped Glitch : " + readings[i] + " C");
            }
            else if (readings[i] > 8) {
                System.out.println(
                        "Danger Spike Halted at Reading #" +
                                (i + 1) + " (" + readings[i] + " C)"
                );
                spikeFound = true;
                break;
            }
        }
        if (!spikeFound) {
            System.out.println("All Safe");
        }
    }
}

