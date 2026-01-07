package Searching;

import java.util.Scanner;

public class LinearSearch {
    
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n, num, i;
        System.out.print("Enter number of elements: ");
        n = sc.nextInt();
        int Arr[] = new int[n];

        System.out.print("Enter " + n + " Elements: ");
        for (i = 0; i < n; i++) 
        {
            Arr[i] = sc.nextInt();
        }

        System.out.println("Enter number to search: ");
        num = sc.nextInt();
        
        boolean found = false; // Variable to track if the number is found
        
        for (i = 0; i < n; i++) 
        {
            if (num == Arr[i]) 
            {
                System.out.println(num + " is found at index: " + i);
                found = true;
                break; // Break the loop since we found the element
            }
        }
        
        if (!found) 
        {
            System.out.println(num + " is not found.");
        }

        sc.close();
    }
}
