
package day04;

public class StringSubstring {

    public static void main(String[] args) {

        String text = "Java Backend Development";

        System.out.println("Original: " + text);
        System.out.println("Substring: " + text.substring(5));
        System.out.println("Extracted: " + text.substring(5, 12));
    }
}
