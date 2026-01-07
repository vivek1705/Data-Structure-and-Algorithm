// package Sorting;

// import java.util.Scanner;

// public class BubbleSort 
// {
//         int n, temp, i, j;
//         // ascending order 
//         public void ascending(int[] arr)
//         {
//             for(i=0; i<n-1; i++)
//             {
//                 for(j=0; j<n-1-i; j++)
//                 {
//                     if(arr[j] > arr[j+1])
//                     {
//                         temp = arr[j+1];
//                         arr[j+1] = arr[j];
//                         arr[j] = temp;
//                     }
//                 }
//             }
//             System.out.print("Sorted array in Ascending order: ");
//             {
//                 for(i=0; i<n; i++)
//                 {
//                     System.out.print(arr[i]+ " ");
//                 }
//             }
//             System.out.println();
//         }

//         //descending 
//         public void descending(int[] arr)
//         {
//             for(i=0; i<n-1; i++)
//             {
//                 for(j=0; j<n-1-i; j++)
//                 {
//                     if(arr[j] < arr[j+1])
//                     {
//                         temp = arr[j+1];
//                         arr[j+1] = arr[j];
//                         arr[j] = temp;
//                     }
//                 }
//             }
//             System.out.print("Sorted array in Descending order: ");
//             {
//                 for(i=0; i<n; i++)
//                 {
//                     System.out.print(arr[i] + " ");
//                 }
//             }
//         }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         BubbleSort bb = new BubbleSort();
//         int n,i;
//         System.out.print("Enter number of elements: ");
//         n = sc.nextInt();
//         bb.n = n;

//         // array ceration
//         int arr[] = new int[n];

//         System.out.print("Enter " +n+ " elements: ");
//         for(i=0; i<n; i++)
//         {
//             arr[i] = sc.nextInt();
//         }

//         System.out.print("Original array is: ");
//         for(i=0; i<n; i++)
//         {
//             System.out.print(arr[i]+ " ");
//         }
//         System.out.println( );

//         bb.ascending(arr);
//         bb.descending(arr);

//         sc.close();
        
//     }    
// }



public class BubbleSort { 
    public static void bubbleSort(int[] arr) { 
        int n = arr.length; 
        // Traverse through all array elements 
        for (int i = 0; i < n - 1; i++) { 
            // Last i elements are already in place 
            for (int j = 0; j < n - i - 1; j++) { 
                // Swap if the element is greater than the next 
                if (arr[j] > arr[j + 1]) { 
                    // swap arr[j] and arr[j+1] 
                    int temp = arr[j]; 
                    arr[j] = arr[j + 1]; 
                    arr[j + 1] = temp; 
                } 
            } 
        } 
    } 
    public static void main(String[] args) {
        int arr[] = {5,3,8,4,2};
        bubbleSort(arr);
        
    }            

} 