import java.util.Scanner;

public class ArrayInsertion{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,i;
        System.out.println("Enter Size: ");
        n = sc.nextInt();

        // array declaration 
        int a[] = new int[n];
        int b[] = new int[n+1];

        System.out.println("Enter Elements: ");
        for(i=0; i<n; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.println("Elements are: ");
        for(i=0; i<n; i++)
        {
            System.out.println(a[i]);
        }

        System.out.println("Enter Index: ");
        int index = sc.nextInt();
        System.out.println("Enter value to insert: ");
        int value = sc.nextInt();

        for(i=0; i<n+1; i++)
        {
            if(i < index)
            {
                b[i] = a[i];
            }
            else if(i == index)
            {
                b[i] = value;
            }
            else
            {
                b[i] = a[i-1];
            }
        }

        System.out.println("elements are: ");
        for(i=0; i<n+1; i++)
        {
            System.out.println(b[i]);
        }
    }
}