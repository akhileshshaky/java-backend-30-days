
package day05;

public class StaticMethod {

    static void displayMessage() {
        System.out.println("This is a static method.");
    }

    public static void main(String[] args) {
        StaticMethod.displayMessage();
    }
}
