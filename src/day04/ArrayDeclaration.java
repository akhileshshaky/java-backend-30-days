package day04;

public class ArrayDeclaration {

    public static void main(String[] args) {

        int[] numbers = new int[5];

        System.out.println("Array Length: " + numbers.length);

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + ": " + numbers[i]);
        }
    }
}