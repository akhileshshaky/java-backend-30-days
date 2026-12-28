
package day04;

public class ArraySearch {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        int key = 40;
        int index = -1;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] == key) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found.");
        }
    }
}
