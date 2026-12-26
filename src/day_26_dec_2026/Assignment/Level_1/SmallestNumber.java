package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to check whether the first number is the smallest
public class SmallestNumber {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get three numbers from user
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Check whether the first number is strictly smaller than both others
        boolean isFirstSmallest =
                number1 < number2 && number1 < number3;

        // Display the result
        System.out.println("Is the first number the smallest? "
                + isFirstSmallest);

        // Close Scanner
        input.close();
    }
}