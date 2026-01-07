import java.util.Scanner;

public class ArrayManipulation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        // Create array - name arr
        int[] arr = new int[n];

        // Insert elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Display elements
        System.out.println("Array Elements are:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // Access element
        System.out.print("Enter index to access element: ");
        int index = sc.nextInt();
        if (index >= 0 && index < n) {
            System.out.println("Element at index " + index + " is " + arr[index]);
        } else {
            System.out.println("Invalid index");
        }

        // Modify element
        System.out.print("Enter index to modify: ");
        int mIndex = sc.nextInt();
        if (mIndex >= 0 && mIndex < n) {
            System.out.print("Enter new value: ");
            arr[mIndex] = sc.nextInt();
            System.out.println("Element modified successfully");
        } else {
            System.out.println("Invalid index");
        }

        // Delete element (by shifting)
        System.out.print("Enter index to delete element: ");
        int dIndex = sc.nextInt();
        if (dIndex >= 0 && dIndex < n) {
            for (int i = dIndex; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }
            n--; // reduce size
            System.out.println("Element deleted successfully");
        } else {
            System.out.println("Invalid index");
        }
        sc.close();
    }
}
