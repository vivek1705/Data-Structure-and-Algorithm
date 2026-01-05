import java.util.Scanner;

public class PracticeArray {

    // Q1. take array as an input from user, searxh for given number x and print its
    // index.
    public static void printindx() {
        Scanner sc = new Scanner(System.in);

        // get size of array
        System.out.print("Enter size of array : ");
        int size = sc.nextInt();

        // declare array of name numbers
        int[] numbers = new int[size];

        // enter numbers of specific size
        System.out.print("Enter " + size + " numbers : ");
        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }

        // show entered numbers
        System.out.print("Numbers :");
        for (int i = 0; i < size; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        // take element for search
        System.out.print("Enter element to search : ");
        int x = sc.nextInt();

        // check element is present in array
        for (int i = 0; i < size; i++) {
            if (numbers[i] == x) {
                System.out.println("Element " + x + " found at index : " + i);
            }
        }
        sc.close();
    }

    // Q2. Find Minimum and Maximum element from an array
    public static void MinMax() {
        int i, n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        n = sc.nextInt();

        // creating array
        int arr[] = new int[n];

        System.out.println("enter array elements: ");
        for (i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // initializing with first element
        int max = arr[0], min = arr[0];
        for (i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("minimum number is: " + min);
        System.out.println("maximum number is : " + max);
        
        sc.close();
    }

    public static void main(String[] args) {
        // printindx();
        // MinMax();
    }
}
