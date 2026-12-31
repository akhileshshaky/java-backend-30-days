
package day05;

public class MethodOverloadingDifferentTypes {

    static void display(int number) {
        System.out.println("Integer: " + number);
    }

    static void display(String text) {
        System.out.println("String: " + text);
    }

    static void display(double number) {
        System.out.println("Double: " + number);
    }

    public static void main(String[] args) {
        display(100);
        display("Java");
        display(10.5);
    }
}
