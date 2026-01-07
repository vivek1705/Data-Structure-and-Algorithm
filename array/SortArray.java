public class SortArray {

    public static void main(String[] args) {

        int arr[] = {5, 2, 9, 1, 6};
        int temp;

        System.out.print("Array Elements are :");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // ASCENDING ORDER 
        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        System.out.print("Array in Ascending Order:");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // DESCENDING ORDER
        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] < arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        System.out.print("Array in Descending Order:");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

/*
==================== DRY RUN ====================

Original Array:
{5, 2, 9, 1, 6}

-----------------------------------------------
ASCENDING ORDER SORT

i = 0
Compare arr[0]=5 with arr[1]=2 → 5 > 2 → swap
Array → {2, 5, 9, 1, 6}

Compare arr[0]=2 with arr[2]=9 → no swap
Compare arr[0]=2 with arr[3]=1 → 2 > 1 → swap
Array → {1, 5, 9, 2, 6}

Compare arr[0]=1 with arr[4]=6 → no swap

-----------------------------------------------
i = 1
Compare arr[1]=5 with arr[2]=9 → no swap
Compare arr[1]=5 with arr[3]=2 → 5 > 2 → swap
Array → {1, 2, 9, 5, 6}

Compare arr[1]=2 with arr[4]=6 → no swap

-----------------------------------------------
i = 2
Compare arr[2]=9 with arr[3]=5 → 9 > 5 → swap
Array → {1, 2, 5, 9, 6}

Compare arr[2]=5 with arr[4]=6 → no swap

-----------------------------------------------
i = 3
Compare arr[3]=9 with arr[4]=6 → 9 > 6 → swap
Array → {1, 2, 5, 6, 9}

-----------------------------------------------
Final Ascending Array:
{1, 2, 5, 6, 9}

===============================================
DESCENDING ORDER SORT
(starting from ascending array)

i = 0
Compare 1 and 2 → swap → {2, 1, 5, 6, 9}
Compare 2 and 5 → swap → {5, 1, 2, 6, 9}
Compare 5 and 6 → swap → {6, 1, 2, 5, 9}
Compare 6 and 9 → swap → {9, 1, 2, 5, 6}

-----------------------------------------------
i = 1
Compare 1 and 2 → swap → {9, 2, 1, 5, 6}
Compare 2 and 5 → swap → {9, 5, 1, 2, 6}
Compare 5 and 6 → swap → {9, 6, 1, 2, 5}

-----------------------------------------------
i = 2
Compare 1 and 2 → swap → {9, 6, 2, 1, 5}
Compare 2 and 5 → swap → {9, 6, 5, 1, 2}

-----------------------------------------------
i = 3
Compare 1 and 2 → swap → {9, 6, 5, 2, 1}

-----------------------------------------------
Final Descending Array:
{9, 6, 5, 2, 1}

================================================
*/
