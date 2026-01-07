public class SeparateEvenOdd {

    public static void main(String[] args) {

        int arr[] = {10, 15, 8, 21, 4, 7};

        System.out.println("Array Elements:");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.println("Even Numbers:");
        for(int i = 0; i < arr.length; i++){
            if(arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();

        System.out.println("Odd Numbers:");
        for(int i = 0; i < arr.length; i++){
            if(arr[i] % 2 != 0) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}

/*
==================== DRY RUN ====================

Array:
{10, 15, 8, 21, 4, 7}

-----------------------------------------------
Check each element using condition (arr[i] % 2)

i = 0 → arr[0] = 10
10 % 2 = 0 → EVEN → print 10

i = 1 → arr[1] = 15
15 % 2 = 1 → ODD → print 15

i = 2 → arr[2] = 8
8 % 2 = 0 → EVEN → print 8

i = 3 → arr[3] = 21
21 % 2 = 1 → ODD → print 21

i = 4 → arr[4] = 4
4 % 2 = 0 → EVEN → print 4

i = 5 → arr[5] = 7
7 % 2 = 1 → ODD → print 7

-----------------------------------------------
Even Numbers: 10 8 4
Odd Numbers : 15 21 7

================================================
*/
