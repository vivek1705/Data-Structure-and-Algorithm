import java.util.Scanner;

public class ColumnWiseSum {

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

        // Column-wise sum
        for(int j = 0; j < cols; j++) {
            int sum = 0;
            for(int i = 0; i < rows; i++) {
                sum = sum + arr[i][j];
            }
            System.out.println("Sum of column " + j + " = " + sum);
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
Column 0:
sum = 0
1 → sum = 1
4 → sum = 5
7 → sum = 12
Output: Sum of column 0 = 12

-----------------------------------------------
Column 1:
sum = 0
2 → sum = 2
5 → sum = 7
8 → sum = 15
Output: Sum of column 1 = 15

-----------------------------------------------
Column 2:
sum = 0
3 → sum = 3
6 → sum = 9
9 → sum = 18
Output: Sum of column 2 = 18

================================================
*/
