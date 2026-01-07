public class SecondLargestSmallest {

    public static void main(String[] args) {

        int arr[] = {10, 5, 20, 8, 2};

        int smallest, secondSmallest;
        int largest, secondLargest;

        // Initialize
        smallest = secondSmallest = Integer.MAX_VALUE;
        largest = secondLargest = Integer.MIN_VALUE;

        // Logic
        for(int i = 0; i < arr.length; i++) {

            // For smallest & second smallest
            if(arr[i] < smallest) {
                secondSmallest = smallest;
                smallest = arr[i];
            } 
            else if(arr[i] < secondSmallest && arr[i] != smallest) {
                secondSmallest = arr[i];
            }

            // For largest & second largest
            if(arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } 
            else if(arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }

        System.out.println("Second Smallest Element: " + secondSmallest);
        System.out.println("Second Largest Element: " + secondLargest);
    }
}

/*
==================== DRY RUN ====================

Array:
{10, 5, 20, 8, 2}

Initial Values:
smallest = +∞
secondSmallest = +∞
largest = -∞
secondLargest = -∞

-----------------------------------------------
i = 0 → arr[0] = 10

smallest = 10
secondSmallest = +∞

largest = 10
secondLargest = -∞

-----------------------------------------------
i = 1 → arr[1] = 5

5 < smallest (10)
→ secondSmallest = 10
→ smallest = 5

largest remains 10
secondLargest remains -∞

-----------------------------------------------
i = 2 → arr[2] = 20

20 > largest (10)
→ secondLargest = 10
→ largest = 20

-----------------------------------------------
i = 3 → arr[3] = 8

8 > smallest (5) AND 8 < secondSmallest (10)
→ secondSmallest = 8

8 < largest (20) AND 8 > secondLargest (10) → FALSE

-----------------------------------------------
i = 4 → arr[4] = 2

2 < smallest (5)
→ secondSmallest = 5
→ smallest = 2

largest & secondLargest unchanged

-----------------------------------------------
Final Values:
Second Smallest = 5
Second Largest = 10

================================================
*/
