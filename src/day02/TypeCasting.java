
package day02;

public class TypeCasting {

    public static void main(String[] args) {

        // Widening Casting
        int number = 100;
        double widenedNumber = number;

        // Narrowing Casting
        double price = 99.99;
        int narrowedPrice = (int) price;

        System.out.println("""
                ===== TYPE CASTING =====

                Original Integer: %d
                Widened Double: %.2f

                Original Double: %.2f
                Narrowed Integer: %d
                """.formatted(
                number, widenedNumber,
                price, narrowedPrice
        ));
    }
}
