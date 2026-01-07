import java.util.Scanner;

public class RowWiseSum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows, cols;

        System.out.print("Enter number of rows: ");
        rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        cols = sc.nextInt();

        int arr[][] = new int[rows][cols];

        System.out.println("Enter elements of matrix:");
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // Row-wise sum
        for(int i = 0; i < rows; i++) {
            int sum = 0;
            for(int j = 0; j < cols; j++) {
                sum = sum + arr[i][j];
            }
            System.out.println("Sum of row " + i + " = " + sum);
        }

        sc.close();
    }
}

/*
==================== DRY RUN ====================

Input:
rows = 3
cols = 3

Matrix:
1 2 3
4 5 6
7 8 9

-----------------------------------------------
Row 0:
sum = 0
1 → sum = 1
2 → sum = 3
3 → sum = 6
Output: Sum of row 0 = 6

-----------------------------------------------
Row 1:
sum = 0
4 → sum = 4
5 → sum = 9
6 → sum = 15
Output: Sum of row 1 = 15

-----------------------------------------------
Row 2:
sum = 0
7 → sum = 7
8 → sum = 15
9 → sum = 24
Output: Sum of row 2 = 24

================================================
*/
