public class CopyArray {

    public static void main(String[] args) {

        int arr1[] = {10, 20, 30, 40};

        int arr2[] = new int[arr1.length];

        System.out.println("Original Array:");
        for(int i = 0; i < arr1.length; i++){
            System.out.print(arr1[i] + " ");
        }
        System.out.println();

        // Copy elements
        for(int i = 0; i < arr1.length; i++){
            arr2[i] = arr1[i];
        }

        System.out.println("Copied Array:");
        for(int i = 0; i < arr2.length; i++){
            System.out.print(arr2[i] + " ");
        }
    }
}

/*
==================== DRY RUN ====================

Original Array:
{10, 20, 30, 40}

arr2 initially:
{0, 0, 0, 0}

-----------------------------------------------
i = 0
arr2[0] = arr1[0] = 10
arr2 → {10, 0, 0, 0}

i = 1
arr2[1] = arr1[1] = 20
arr2 → {10, 20, 0, 0}

i = 2
arr2[2] = arr1[2] = 30
arr2 → {10, 20, 30, 0}

i = 3
arr2[3] = arr1[3] = 40
arr2 → {10, 20, 30, 40}

-----------------------------------------------
Final Copied Array:
{10, 20, 30, 40}

================================================
*/
