package day_26_dec_2026.Assignment.Level_3;

import java.util.Scanner;

// Class to perform arithmetic operations using switch
class Calculator {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get first number
        System.out.print("Enter first number: ");
        double first = input.nextDouble();

        // Get second number
        System.out.print("Enter second number: ");
        double second = input.nextDouble();

        // Get operator
        System.out.print("Enter operator (+, -, *, /): ");
        String op = input.next();

        // Perform calculation using switch
        switch (op) {
            case "+":
                System.out.println("Result: " + (first + second));
                break;

            case "-":
                System.out.println("Result: " + (first - second));
                break;

            case "*":
                System.out.println("Result: " + (first * second));
                break;

            case "/":
                // Check division by zero
                if (second != 0) {
                    System.out.println("Result: " + (first / second));
                } else {
                    System.out.println("Cannot divide by zero.");
                }
                break;

            default:
                System.out.println("Invalid Operator.");
        }

        // Close Scanner
        input.close();
    }
}
