import java.util.Arrays;
import java.util.Scanner;

public class ArrayManipulation {
    
    // Function to find the maximum element in the array
    public static int findMax(int[] arr) 
    {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) 
        {
            if (arr[i] > max) 
            {
                max = arr[i];
            }
        }
        return max;
    }

    // Function to find the minimum element in the array
    public static int findMin(int[] arr) 
    {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) 
        {
            if (arr[i] < min) 
            {
                min = arr[i];
            }
        }
        return min;
    }

    // Function to calculate the sum of all elements in the array
    public static int calculateSum(int[] arr) 
    {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) 
        {
            sum = sum + arr[i];
        }
        return sum;
    }

    // Function to calculate the average of all elements in the array
    public static double calculateAverage(int[] arr) 
    {
        int sum = calculateSum(arr);
        return (double) sum / arr.length;
    }

    // Function to reverse the array
    public static void reverseArray(int[] arr) 
    {
        int start = 0, end = arr.length - 1;
        while (start < end) 
        {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    // Function to sort the array (ascending order)
    public static void sortArray(int[] arr) 
    {
        Arrays.sort(arr);
    }

    // functin to search element using linear search
    public static boolean searchElement(int[] arr, int key)
    {
        for(int i=0; i<arr.length; i++)
        {
            if(arr[i] == key)
            {
                return true;
            }
        }
        return false;
    }

    // function to get the occurrence(positin) of given element
    public static int countOccurences(int[] arr, int key)
    {
        int count = 0;
        for(int i=0; i<arr.length; i++)
        {
            if(arr[i] == key)
            {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        // Get size of array
        System.out.print("Enter size of Array: ");
        int n = sc.nextInt();

        // Declaration of array
        int arr[] = new int[n];

        // Input elements of array
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Print elements of array
        System.out.print("Array elements are: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // Calling array functions and printing the results
        System.out.println("Maximum element: " + findMax(arr));
        System.out.println("Minimum element: " + findMin(arr));
        System.out.println("Sum of elements: " + calculateSum(arr));
        System.out.println("Average of elements: " + calculateAverage(arr));

        // call reverse function
        reverseArray(arr);
        System.out.print("Array after reversing: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        // call search function 
        System.out.print("Enter Element to Search: ");
        int key = sc.nextInt();
        System.out.println("Element Found: "+ searchElement(arr, key));

        // call Occurences function
        System.out.print("Enter element to count occurrences: ");
        int elementToCount = sc.nextInt();
        System.out.println("Occurrences(position) of " + elementToCount + ": " + countOccurences(arr, elementToCount));


        sc.close();
    }
}
