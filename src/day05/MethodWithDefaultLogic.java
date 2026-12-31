
package day05;

public class MethodWithDefaultLogic {

    static String checkResult(int marks) {
        if (marks >= 33) {
            return "PASS";
        }
        return "FAIL";
    }

    public static void main(String[] args) {
        System.out.println("Result: " + checkResult(75));
        System.out.println("Result: " + checkResult(25));
    }
}
