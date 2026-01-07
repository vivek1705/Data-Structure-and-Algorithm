
import java.util.Scanner;

public class SelectionSort 
{
        int n, temp, i, j;
        // ascending order 
        public void ascending(int[] arr)
        {
            for(i=0; i<n; i++)
            {
                for(j=i+1; j<n; j++)
                {
                    if(arr[i] > arr[j])
                    {
                        temp = arr[j];
                        arr[j] = arr[i];
                        arr[i] = temp;
                    }
                }
            }
            System.out.print("Sorted array in Ascending order: ");
            {
                for(i=0; i<n; i++)
                {
                    System.out.print(arr[i]+ " ");
                }
            }
            System.out.println();
        }

        //descending 
        public void descending(int[] arr)
        {
            for(i=0; i<n; i++)
            {
                for(j=i+1; j<n; j++)
                {
                    if(arr[i] < arr[j])
                    {
                        temp = arr[j];
                        arr[j] = arr[i];
                        arr[i] = temp;
                    }
                }
            }
            System.out.print("Sorted array in Descending order: ");
            {
                for(i=0; i<n; i++)
                {
                    System.out.print(arr[i] + " ");
                }
            }
        }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SelectionSort ss = new SelectionSort();
        int n,i;
        System.out.print("Enter number of elements: ");
        n = sc.nextInt();
        ss.n = n;

        // array ceration
        int arr[] = new int[n];

        System.out.print("Enter " +n+ " elements: ");
        for(i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.print("Original array is: ");
        for(i=0; i<n; i++)
        {
            System.out.print(arr[i]+ " ");
        }
        System.out.println( );

        ss.ascending(arr);
        ss.descending(arr);
        
    }    
}
