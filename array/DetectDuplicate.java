public class DetectDuplicate {

    public static void main(String[] args) {

        int arr[] = {2, 4, 5, 2, 7, 4, 9};

        System.out.print("Duplicate Elements:");

        for(int i = 0; i < arr.length; i++) {
            for(int j = i + 1; j < arr.length; j++) {
                if(arr[i] == arr[j]) {
                    System.out.print(arr[i] +" ");
                    break; // avoid printing same duplicate again
                }
            }
        }
    }
}

/*
==================== DRY RUN ====================

Array:
{2, 4, 5, 2, 7, 4, 9}

i = 0 → arr[0] = 2
Compare with arr[1]=4 → no
Compare with arr[2]=5 → no
Compare with arr[3]=2 → MATCH → print 2

i = 1 → arr[1] = 4
Compare with arr[2]=5 → no
Compare with arr[3]=2 → no
Compare with arr[5]=4 → MATCH → print 4

i = 2 → arr[2] = 5
No duplicate found

Final Output:
2
4

================================================
*/
