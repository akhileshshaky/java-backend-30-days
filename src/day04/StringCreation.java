
package day04;

public class StringCreation {

    public static void main(String[] args) {

        String str1 = "Java";
        String str2 = new String("Backend");

        System.out.println("String Literal: " + str1);
        System.out.println("Using new Keyword: " + str2);
        System.out.println("Combined: " + str1 + " " + str2);
    }
}
