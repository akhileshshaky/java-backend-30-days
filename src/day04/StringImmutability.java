
package day04;

public class StringImmutability {

    public static void main(String[] args) {

        String original = "Java";

        String modified = original.concat(" Backend");

        System.out.println("Original String: " + original);
        System.out.println("Modified String: " + modified);
    }
}
