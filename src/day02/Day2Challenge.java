package day02;
import java.util.Scanner;

public class Day2Challenge {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int MAX_MARKS = 100;
        final int PASS_MARKS = 33;
        final int SUBJECTS = 5;

        int totalMarks = 0;
        boolean allPassed = true;

        for (int i = 1; i <= SUBJECTS; i++) {

            System.out.print("Enter marks for Subject " + i + ": ");
            int marks = scanner.nextInt();

            if (marks < 0 || marks > MAX_MARKS) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
                scanner.close();
                return;
            }

            totalMarks += marks;

            if (marks < PASS_MARKS) {
                allPassed = false;
            }
        }

        int totalMaxMarks = MAX_MARKS * SUBJECTS;

        double percentage =
                (double) totalMarks / totalMaxMarks * 100;

        String result = allPassed ? "PASS" : "FAIL";

        String grade;

        if (!allPassed) {
            grade = "F";
        } else if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else {
            grade = "D";
        }

        System.out.println("\n STUDENT RESULT");

        System.out.println("Total Marks: " + totalMarks
                + " / " + totalMaxMarks);

        System.out.printf("Percentage: %.2f%%%n", percentage);

        System.out.println("Result: " + result);
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}
