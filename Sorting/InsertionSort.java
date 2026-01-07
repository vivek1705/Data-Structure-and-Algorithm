

import java.util.Scanner;

public class InsertionSort {
    int n, temp, i, j;

    // ascending order
    public void ascending(int[] arr) {
        for (i = 1; i < n; i++) {
            temp = arr[i];
            j = i - 1;

            while (j >= 0 && arr[j] > temp) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = temp;
        }
        System.out.print("Sorted array in Ascending order: ");
        for (i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // descending
    public void descending(int[] arr) {
        for (i = 1; i < n; i++) {
            temp = arr[i];
            j = i - 1;

            while (j >= 0 && arr[j] < temp) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = temp;
        }
        System.out.print("Sorted array in Descending order: ");
        for (i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        InsertionSort is = new InsertionSort();
        int n, i;
        System.out.print("Enter number of elements: ");
        n = sc.nextInt();
        is.n = n;

        // array creation
        int arr[] = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Original array is: ");
        for (i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        is.ascending(arr);
        is.descending(arr);

        sc.close();
    }
}