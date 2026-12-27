
package day02;

public class DataTypesDemo {

    public static void main(String[] args) {

        byte age = 21;
        short year = 2026;
        int salary = 30000;
        long population = 8000000000L;

        float price = 99.50f;
        double percentage = 85.75;

        char grade = 'A';
        boolean isJavaFun = true;

        System.out.println("""
                ===== PRIMITIVE DATA TYPES =====

                Byte: %d
                Short: %d
                Integer: %d
                Long: %d
                Float: %.2f
                Double: %.2f
                Character: %c
                Boolean: %b
                """.formatted(
                age, year, salary, population,
                price, percentage, grade, isJavaFun
        ));
    }
}
