package day_26_dec_2026;

public class DepositAudit {
    public static void main(String[] args) {
        int[] deposits = {500, 0, 1200, 99999, 300};
        int total = 0;

        for (int amount : deposits) {
            if (amount == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }
            if (amount == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }
            total = total + amount;
        }
        System.out.println("Audited Valid Total: Rs " + total);
    }
}

