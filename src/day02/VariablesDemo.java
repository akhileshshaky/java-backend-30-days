
package day02;

public class VariablesDemo {

    public static void main(String[] args) {

        String name = "Akhilesh";
        int age = 21;
        double height = 5.9;
        boolean isStudent = true;
        char grade = 'A';

        // Constant variable
        final String COLLEGE = "OIST Bhopal";

        System.out.println("""
                ===== STUDENT INFORMATION =====

                Name: %s
                Age: %d
                Height: %.2f
                Student: %b
                Grade: %c
                College: %s
                """.formatted(
                name, age, height,
                isStudent, grade, COLLEGE
        ));
    }
}
