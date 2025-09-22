package calculator;

import java.util.Scanner;

public class Calculator {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("  Calculator ");

        System.out.println("Enter First Number:");
        double num1 = sc.nextDouble();

        System.out.println("Enter an operator (+, -, *, /):");
        char operator = sc.next().charAt(0);

        System.out.println("Enter Second Number:");
        double num2 = sc.nextDouble();

        double result = 0;
        boolean valid = true;

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Cannot divide by zero");
                } else {
                    System.out.println("Result = " + (num1 / num2));
                }
                break;
            default:
                System.out.println("Invalid operator!");
        }
    }
}
