
package day04;

public class StringMethods {

    public static void main(String[] args) {

        String text = " Java Backend ";

        System.out.println("Original: [" + text + "]");
        System.out.println("Trim: [" + text.trim() + "]");
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());
        System.out.println("Contains Java: " + text.contains("Java"));
        System.out.println("Equals: " + text.trim().equals("Java Backend"));
        System.out.println("Ignore Case: " + text.trim().equalsIgnoreCase("java backend"));
    }
}
