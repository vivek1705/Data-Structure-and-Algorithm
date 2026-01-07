public class CountOccurrence {

    public static void main(String[] args) {

        int arr[] = {2, 5, 3, 5, 7, 5, 9};

        int key = 5;
        int count = 0;

        System.out.println("Array Elements:");
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        for(int i=0; i<arr.length; i++){
            if(arr[i] == key) {
                count++;
            }
        }

        System.out.println("Element to search: " + key);
        System.out.println("Number of occurrences: " + count);
    }
}

/*
==================== DRY RUN ====================

Array:
{2, 5, 3, 5, 7, 5, 9}

Key element = 5

-----------------------------------------------
Initial Values:
count = 0

-----------------------------------------------
Iteration 1:
i = 0 → arr[0] = 2
2 == 5 → FALSE
count = 0

Iteration 2:
i = 1 → arr[1] = 5
5 == 5 → TRUE
count = 1

Iteration 3:
i = 2 → arr[2] = 3
3 == 5 → FALSE
count = 1

Iteration 4:
i = 3 → arr[3] = 5
5 == 5 → TRUE
count = 2

Iteration 5:
i = 4 → arr[4] = 7
7 == 5 → FALSE
count = 2

Iteration 6:
i = 5 → arr[5] = 5
5 == 5 → TRUE
count = 3

Iteration 7:
i = 6 → arr[6] = 9
9 == 5 → FALSE
count = 3

-----------------------------------------------
Final Count:
Element 5 occurs 3 times

================================================
*/
