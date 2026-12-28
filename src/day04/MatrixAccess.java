
package day04;

public class MatrixAccess {

    public static void main(String[] args) {

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };

        System.out.println("Element at [0][0]: " + matrix[0][0]);
        System.out.println("Element at [1][2]: " + matrix[1][2]);
        System.out.println("Total Rows: " + matrix.length);
        System.out.println("Total Columns: " + matrix[0].length);
    }
}
