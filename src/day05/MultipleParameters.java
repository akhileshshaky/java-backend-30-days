
package day05;

public class MultipleParameters {

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        int result = add(10, 20, 30);
        System.out.println("Total: " + result);
    }
}
