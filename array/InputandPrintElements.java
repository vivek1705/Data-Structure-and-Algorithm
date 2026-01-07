import java.util.Scanner;

public class InputandPrintElements {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        System.out.println("Enter size of Array: ");
        int n = sc.nextInt();

        // create array 
        int arr[] = new int[n];

        System.out.print("Enter " +n+ " Elements : ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        // display array elements
        System.out.print("Array Elements are : ");
        for(int i=0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

    sc.close();
    }
}