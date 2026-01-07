public class ReverseArray {

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        int temp;
        int start = 0;
        int end = arr.length - 1;

        System.out.print("Original Array:");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // Reverse array 
        while(start < end) {
            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }

        System.out.print("Reversed Array:");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

/*
==================== DRY RUN ====================

Original Array:
{10, 20, 30, 40, 50}

Initial Values:
start = 0, end = 4

-----------------------------------------------
Iteration 1:
Swap arr[0] and arr[4]
10 ↔ 50

Array → {50, 20, 30, 40, 10}
start = 1, end = 3

-----------------------------------------------
Iteration 2:
Swap arr[1] and arr[3]
20 ↔ 40

Array → {50, 40, 30, 20, 10}
start = 2, end = 2

-----------------------------------------------
Loop stops (start == end)

Final Reversed Array:
{50, 40, 30, 20, 10}

================================================
*/
