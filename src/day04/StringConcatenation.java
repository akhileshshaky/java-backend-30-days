
package day04;

public class StringConcatenation {

    public static void main(String[] args) {

        String firstName = "Akhilesh";
        String role = "Java Backend Developer";

        String result = firstName + " - " + role;

        System.out.println("Using + : " + result);

        String message = firstName.concat(" is learning ").concat(role);

        System.out.println("Using concat(): " + message);
    }
}
