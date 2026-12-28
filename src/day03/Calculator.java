package day03;

import java.util.Scanner;
public class Calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter first Number : ");
        double a = sc.nextDouble();
        System.out.println("Enter Second Number : ");
        double b = sc.nextDouble();
        System.out.println("choose the operator '+,-,*,/,% ");
        String operator = sc.next();

        switch(operator){
            case "+":
                double sum = a+b;
                System.out.println("Addition of "+a+" + "+b+" = "+sum);
                break;
            case "-":
                double sub = a-b;
                System.out.println("subtraction of "+a+" - "+b+" = "+sub);
                break;
            case "*":
                double mul = a*b;
                System.out.println("Multiplication of "+a+" * "+b+" = "+mul);
                break;
            case "/":
                if (b == 0) {
                    System.out.println("Cannot divide by zero!");
                } else {
                    System.out.println("Result: " + (a / b));
                }
                break;
            case "%":
                if (b == 0) {
                    System.out.println("Cannot calculate modulus with zero!");
                } else {
                    System.out.println("Result: " + (a % b));
                }
                break;
            default:
                System.out.println("Invalid operator!");
        }
        sc.close();

    }
}
