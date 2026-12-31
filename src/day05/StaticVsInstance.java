
package day05;

public class StaticVsInstance {

    static void staticMethod() {
        System.out.println("Static method called.");
    }

    void instanceMethod() {
        System.out.println("Instance method called.");
    }

    public static void main(String[] args) {
        staticMethod();

        StaticVsInstance obj = new StaticVsInstance();
        obj.instanceMethod();
    }
}
