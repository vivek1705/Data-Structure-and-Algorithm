
import java.util.Scanner;

public class ArrayDelet{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,i;
        System.out.println("Enter Size:");
        n = sc.nextInt();

        // array Declaration
        int a[] = new int[n];
        int b[] = new int[n-1];

        System.out.println("Enter elements: ");
        for(i=0; i<n; i++)
        {
            a[i] = sc.nextInt();
        }
        System.out.println("Elements are: ");
        for(i=0; i<n; i++)
        {
            System.out.println(a[i]);
        }

    System.out.println("Enter index to delet: ");
    int index = sc.nextInt();
    for(i=0; i<a.length; i++)
    {
        if(i < index)
        {
            b[i] = a[i];
        }
        else if(i == index)
        {
            continue;
        }
        else 
        {
            b[i-1] = a[i];
        }
    }
    System.out.println("Elements are: ");
    for(i=0; i<n-1; i++)
        {
            System.out.println(b[i]);
        }
        sc.close();
    }
}