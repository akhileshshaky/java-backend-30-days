
package day04;

public class ArrayUpdate {

    public static void main(String[] args) {

        int[] marks = {75, 80, 65, 90, 85};

        System.out.println("Before Update:");

        for (int mark : marks) {
            System.out.print(mark + " ");
        }

        marks[2] = 95;

        System.out.println("\nAfter Update:");

        for (int mark : marks) {
            System.out.print(mark + " ");
        }

        System.out.println();
    }
}
