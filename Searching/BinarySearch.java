package Searching;

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, num, i, first = 0, last, middle;
        boolean found = false;
        
        System.out.print("Enter number of elements: ");
        n = sc.nextInt();
        
        // Create array
        int arr[] = new int[n];
        
        System.out.println("Enter " + n + " elements: ");
        for (i = 0; i < n; i++) 
        {
            arr[i] = sc.nextInt();
        }
        
        System.out.print("Enter element to search: ");
        num = sc.nextInt();
        
        // Set last index to the highest index of the array
        last = n - 1;
        
        while (last >= first) {
            middle = (first + last) / 2;
            
            if (num > arr[middle]) 
            {
                first = middle + 1;
            } 
            else if (num < arr[middle]) 
            {
                last = middle - 1;
            } 
            else 
            {
                System.out.println(num + " is found at index: " + middle);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Element not found.");
        }

        sc.close();
    }
}
