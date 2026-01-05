import java.util.Scanner;

public class MultiDimensionalArray {

    public static void Method1() {
        // Creating a 2D array
        int[][] matrix = new int[3][4];

        // Initializing elements in the 2D array
        matrix[0][0] = 1;
        matrix[0][1] = 2;
        matrix[0][2] = 3;
        matrix[0][3] = 4;

        matrix[1][0] = 5;
        matrix[1][1] = 6;
        matrix[1][2] = 7;
        matrix[1][3] = 8;

        matrix[2][0] = 9;
        matrix[2][1] = 10;
        matrix[2][2] = 11;
        matrix[2][3] = 12;

        // Accessing elements in the 2D array
        System.out.println(matrix[1][2]); // Output: 7

        // Iterating through a 2D array using nested loops
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println(); // Move to the next row
        }
    }

    public static void Method2() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of Row: ");
        int row = sc.nextInt();
        System.out.println("Enter size of Columns: ");
        int column = sc.nextInt();

        int a[][] = new int[row][column];

        System.out.println("Enter elements: ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("2D array is:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }

    public static void main(String[] args) {
        Method1();
        Method2();

    }
}
