package day_26_dec_2026.Assignment.Level_1;

import java.util.Scanner;

// Class to check which number is the largest
public class LargestNumber {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get three numbers from user
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Check whether each number is strictly larger than the other two
        boolean isFirstLargest =
                number1 > number2 && number1 > number3;
        boolean isSecondLargest =
                number2 > number1 && number2 > number3;
        boolean isThirdLargest =
                number3 > number1 && number3 > number2;

        // Display the results
        System.out.println("Is the first number the largest? "
                + isFirstLargest);
        System.out.println("Is the second number the largest? "
                + isSecondLargest);
        System.out.println("Is the third number the largest? "
                + isThirdLargest);

        // Close Scanner
        input.close();
    }
}