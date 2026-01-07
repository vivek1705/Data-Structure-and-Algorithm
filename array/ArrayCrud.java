import java.util.Scanner;

public class ArrayCRUD
{

    // Function to add an element at the end of the array
    public static int[] addElement(int[] arr, int element) {
        int[] newArr = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        newArr[arr.length] = element;
        return newArr;
    }

    // Function to delete an element at a specified index
    public static int[] deleteElement(int[] arr, int index) {
        if (index < 0 || index >= arr.length) {
            System.out.println("Invalid index.");
            return arr;
        }
        
        int[] newArr = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index) {
                newArr[j++] = arr[i];
            }
        }
        return newArr;
    }

    // Function to update an element at a specified index
    public static void updateElement(int[] arr, int index, int newValue) {
        if (index < 0 || index >= arr.length) {
            System.out.println("Invalid index.");
        } else {
            arr[index] = newValue;
            System.out.println("Element updated.");
        }
    }
    
    // Function to display all elements in the array
    public static void displayArray(int[] arr) {
        System.out.print("Array Elements: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initializing the array
        System.out.print("Enter the initial size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Main menu for CRUD operations
        while (true) {
            System.out.println("\n--- Array CRUD Operations ---");
            System.out.println("1. Add Element");
            System.out.println("2. Display Array");
            System.out.println("3. Update Element");
            System.out.println("4. Delete Element");
            System.out.println("5. Exit");
            System.out.print("Choose an operation: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter element to add: ");
                    int element = sc.nextInt();
                    arr = addElement(arr, element);
                    System.out.println("Element added.");
                    break;
                case 2:
                    displayArray(arr);
                    break;
                case 3:
                    System.out.print("Enter index to update: ");
                    int index = sc.nextInt();
                    System.out.print("Enter new value: ");
                    int newValue = sc.nextInt();
                    updateElement(arr, index, newValue);
                    break;
                case 4:
                    System.out.print("Enter index to delete: ");
                    int delIndex = sc.nextInt();
                    arr = deleteElement(arr, delIndex);
                    System.out.println("Element deleted.");
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}

