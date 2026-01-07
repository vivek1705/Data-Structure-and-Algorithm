import java.util.Scanner;

public class SumOfMatrix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows, cols;
        int sum = 0;

        System.out.print("Enter number of rows: ");
        rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        cols = sc.nextInt();

        int arr[][] = new int[rows][cols];

        System.out.println("Enter elements of matrix:");
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
                sum = sum + arr[i][j]; // add element to sum
            }
        }

        System.out.println("Sum of all elements in matrix: " + sum);

        sc.close();
    }
}

/*
==================== DRY RUN ====================

Input:
rows = 2
cols = 3

Matrix elements:
1 2 3
4 5 6

-----------------------------------------------
Initial sum = 0

i = 0, j = 0 → arr[0][0] = 1 → sum = 0 + 1 = 1
i = 0, j = 1 → arr[0][1] = 2 → sum = 1 + 2 = 3
i = 0, j = 2 → arr[0][2] = 3 → sum = 3 + 3 = 6

i = 1, j = 0 → arr[1][0] = 4 → sum = 6 + 4 = 10
i = 1, j = 1 → arr[1][1] = 5 → sum = 10 + 5 = 15
i = 1, j = 2 → arr[1][2] = 6 → sum = 15 + 6 = 21

-----------------------------------------------
Final Sum = 21

================================================
*/
