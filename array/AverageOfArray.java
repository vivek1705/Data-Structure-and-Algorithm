public class AverageOfArray {

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        int sum = 0;
        double average;

        System.out.println("Array Elements:");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
            sum = sum + arr[i];
        }
        System.out.println();

        average = (double) sum / arr.length;

        System.out.println("Sum of elements = " + sum);
        System.out.println("Average of elements = " + average);
    }
}

/*
==================== DRY RUN ====================

Array:
{10, 20, 30, 40, 50}

-----------------------------------------------
Initial Values:
sum = 0

-----------------------------------------------
Iteration 1:
i = 0 → arr[0] = 10
sum = 0 + 10 = 10

Iteration 2:
i = 1 → arr[1] = 20
sum = 10 + 20 = 30

Iteration 3:
i = 2 → arr[2] = 30
sum = 30 + 30 = 60

Iteration 4:
i = 3 → arr[3] = 40
sum = 60 + 40 = 100

Iteration 5:
i = 4 → arr[4] = 50
sum = 100 + 50 = 150

-----------------------------------------------
Total Sum = 150
Number of elements = 5

Average = sum / length
Average = 150 / 5 = 30.0

================================================
*/
