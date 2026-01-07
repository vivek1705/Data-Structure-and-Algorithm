public class PrintUnique {

    public static void main(String[] args) {

        int arr[] = {2, 4, 5, 2, 7, 4, 9};

        System.out.println("Array Elements : ");
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println( );

        System.out.print("Array after removing duplicates:");

        for(int i = 0; i < arr.length; i++) {

            boolean isDuplicate = false;

            for(int j = 0; j < i; j++) {
                if(arr[i] == arr[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if(!isDuplicate) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}

/*
==================== DRY RUN ====================

Array:
{2, 4, 5, 2, 7, 4, 9}

i = 0 → 2
No previous elements → print 2

i = 1 → 4
Compare with 2 → no match → print 4

i = 2 → 5
Compare with 2, 4 → no match → print 5

i = 3 → 2
Compare with 2 → MATCH → duplicate → do not print

i = 4 → 7
No duplicate → print 7

i = 5 → 4
Compare with 4 → MATCH → duplicate → do not print

i = 6 → 9
No duplicate → print 9

Final Output:
2 4 5 7 9

================================================
*/

