
package day02;

public class Operators {

    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        System.out.println("""
                ===== ARITHMETIC OPERATORS =====

                Addition: %d
                Subtraction: %d
                Multiplication: %d
                Division: %d
                Modulus: %d
                """.formatted(
                a + b, a - b, a * b, a / b, a % b
        ));

        System.out.println("""
                ===== RELATIONAL OPERATORS =====

                a > b: %b
                a < b: %b
                a == b: %b
                a != b: %b
                """.formatted(
                a > b, a < b, a == b, a != b
        ));

        System.out.println("""
                ===== LOGICAL OPERATORS =====

                AND: %b
                OR: %b
                NOT: %b
                """.formatted(
                a > 10 && b < 20,
                a < 10 || b < 20,
                !(a > b)
        ));

        System.out.println("""
                ===== UNARY OPERATORS =====
                """);

        int number = 5;

        System.out.println("Original: " + number);
        System.out.println("Pre Increment: " + (++number));
        System.out.println("Post Increment: " + (number++));
        System.out.println("After Post Increment: " + number);

        System.out.println("""
                ===== ASSIGNMENT OPERATORS =====
                """);

        int value = 10;
        value += 5;

        System.out.println("After += 5: " + value);

        System.out.println("""
                ===== TERNARY OPERATOR =====
                """);

        int age = 21;

        String result = age >= 18 ? "Adult" : "Minor";

        System.out.println("Age: " + age);
        System.out.println("Result: " + result);
    }
}
