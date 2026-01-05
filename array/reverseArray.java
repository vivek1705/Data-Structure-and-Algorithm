import java.util.Scanner;
public class reverseArray 
{
    public static void main(String[] args) {
    int i,n;
    Scanner sc = new Scanner(System.in);
   
    System.out.print("enter size of array: ");
    n = sc.nextInt();
    
     // creating array
    int arr[] = new int[n];
    System.out.print("Enter elements: ");
    for(i=0; i<n; i++)
    {
        arr[i] = sc.nextInt();
    }
    System.out.print("Original Array Elements are: ");
    for(i=0; i<n; i++)
    {
        System.out.print(arr[i] + " ");
    }
    System.out.println();
   // reverse all array elements
    
    System.out.print("Reverse Array Elements are: ");
    for(i=n-1; i>=0; i--)
    {
        System.out.print(arr[i] + " ");
    }
    
    sc.close();
    }
}
