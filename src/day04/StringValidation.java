
package day04;

public class StringValidation {

    public static void main(String[] args) {

        String email = "  student@example.com  ";

        String cleanedEmail = email.trim();

        System.out.println("Original: [" + email + "]");
        System.out.println("Cleaned: [" + cleanedEmail + "]");

        System.out.println("Contains @: " + cleanedEmail.contains("@"));
        System.out.println("Ends with .com: " + cleanedEmail.endsWith(".com"));
        System.out.println("Is empty: " + cleanedEmail.isEmpty());
    }
}
