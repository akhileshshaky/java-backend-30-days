
package day04;

public class StringComparisonHandling {

    public static void main(String[] args) {

        String str1 = "Java";
        String str2 = new String("Java");
        String str3 = "java";

        System.out.println("Reference Comparison: " + (str1 == str2));
        System.out.println("Content Comparison: " + str1.equals(str2));
        System.out.println("Ignore Case: " + str1.equalsIgnoreCase(str3));
    }
}
