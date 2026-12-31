
package day05;

public class InstanceMethod {

    void displayMessage() {
        System.out.println("This is an instance method.");
    }

    public static void main(String[] args) {
        InstanceMethod obj = new InstanceMethod();
        obj.displayMessage();
    }
}
