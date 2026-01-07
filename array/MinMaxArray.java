public class MinMaxArray {

    public static void main(String[] args) {

        int arr[] = {10, 3, 7, 99, 1, -10};

        int Min = arr[0];
        int Max = arr[0];

        System.out.println("Array Elements are : ");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        for(int i = 1; i < arr.length; i++){
            if(arr[i] < Min) {
                Min = arr[i];
            }

            if(arr[i] > Max) {
                Max = arr[i];
            }
        }

        System.out.println("minimum element from array is : " + Min);
        System.out.println("maximum element from array is : " + Max);
    }
}

/*
==================== DRY RUN ====================

Array: {10, 3, 7, 99, 1, -10}

Initial Values:
Min = arr[0] = 10
Max = arr[0] = 10

------------------------------------------------
Iteration 1:
i = 1 → arr[1] = 3

3 < Min (10) → TRUE → Min = 3
3 > Max (10) → FALSE → Max = 10

Min = 3, Max = 10

------------------------------------------------
Iteration 2:
i = 2 → arr[2] = 7

7 < Min (3) → FALSE
7 > Max (10) → FALSE

Min = 3, Max = 10

------------------------------------------------
Iteration 3:
i = 3 → arr[3] = 99

99 < Min (3) → FALSE
99 > Max (10) → TRUE → Max = 99

Min = 3, Max = 99

------------------------------------------------
Iteration 4:
i = 4 → arr[4] = 1

1 < Min (3) → TRUE → Min = 1
1 > Max (99) → FALSE

Min = 1, Max = 99

------------------------------------------------
Iteration 5:
i = 5 → arr[5] = -10

-10 < Min (1) → TRUE → Min = -10
-10 > Max (99) → FALSE

Min = -10, Max = 99

------------------------------------------------
Final Output:
Minimum element = -10
Maximum element = 99

================================================
*/
