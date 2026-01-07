import java.util.Scanner;

public class CreateDisplay2DArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int row, column;
        System.out.println("Enter number of Rows : ");
        row = sc.nextInt();

        System.out.println("Entere number of Columns : ");
        column = sc.nextInt();

        int matrix[][] = new int[row][column];

        // input elements
        System.out.println("Enter elements of Array : ");
        for(int i=0; i<row; i++){
            for(int j=0; j<column; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        //display elements
        System.out.println("2D Matrix is : ");
        for(int i=0; i<row; i++){
            for(int j=0; j<column; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}

//          int matrix[][] = {
//             {1, 2, 3},
//             {4, 5, 6}
//         };

//         int row = 2;
//         int column = 3;

//         // Display elements
//         System.out.println("2D Matrix is : ");
//         for(int i = 0; i < row; i++) {
//             for(int j = 0; j < column; j++) {
//                 System.out.print(matrix[i][j] + " ");
//             }
//             System.out.println();
//         }
/*
==================== DRY RUN ====================

Input:
rows = 2
cols = 3

Elements entered:
1 2 3
4 5 6

-----------------------------------------------
Array structure:
arr[0][0] = 1   arr[0][1] = 2   arr[0][2] = 3
arr[1][0] = 4   arr[1][1] = 5   arr[1][2] = 6

-----------------------------------------------
Display Process:

i = 0
j = 0 → print 1
j = 1 → print 2
j = 2 → print 3
(new line)

i = 1
j = 0 → print 4
j = 1 → print 5
j = 2 → print 6

-----------------------------------------------
Output:
1 2 3
4 5 6

================================================
*/