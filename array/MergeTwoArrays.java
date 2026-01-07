public class MergeTwoArrays {

    public static void main(String[] args) {

        int arr1[] = {1, 3, 5};
        int arr2[] = {2, 4, 6};

        int n1 = arr1.length;
        int n2 = arr2.length;

        int arr3[] = new int[n1 + n2];

        int index = 0;

        // Copy elements of first array
        for(int i = 0; i < n1; i++) {
            arr3[index] = arr1[i];
            index++;
        }

        // Copy elements of second array
        for(int i = 0; i < n2; i++) {
            arr3[index] = arr2[i];
            index++;
        }

        System.out.println("Merged Array:");
        for(int i = 0; i < arr3.length; i++) {
            System.out.print(arr3[i] + " ");
        }
    }
}

/*
==================== DRY RUN ====================

Array 1:
{1, 3, 5}

Array 2:
{2, 4, 6}

Sizes:
n1 = 3
n2 = 3

Merged array size = n1 + n2 = 6
arr3 = {_, _, _, _, _, _}

-----------------------------------------------
Copy arr1 into arr3

i = 0 → arr3[0] = 1
arr3 = {1, _, _, _, _, _}

i = 1 → arr3[1] = 3
arr3 = {1, 3, _, _, _, _}

i = 2 → arr3[2] = 5
arr3 = {1, 3, 5, _, _, _}

index = 3

-----------------------------------------------
Copy arr2 into arr3

i = 0 → arr3[3] = 2
arr3 = {1, 3, 5, 2, _, _}

i = 1 → arr3[4] = 4
arr3 = {1, 3, 5, 2, 4, _}

i = 2 → arr3[5] = 6
arr3 = {1, 3, 5, 2, 4, 6}

-----------------------------------------------
Final Merged Array:
{1, 3, 5, 2, 4, 6}

================================================
*/
