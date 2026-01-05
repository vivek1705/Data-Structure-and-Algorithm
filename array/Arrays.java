import java.util.Scanner;

public class Arrays {
    
    // array elements directly assign 
    public static void type1() 
    {
        int[] marks = new int[3];       // array initialize type 1
        // int marks[] = new int[3]     // array initialize type 2
        // int marks[] = {90,95,91};    // array initialize with declaration type 3

        // array declaration
        marks[0] = 90;
        marks[1] = 95;
        marks[2] = 91;

        // System.out.println(marks[0]);
        // System.out.println(marks[1]);
        // System.out.println(marks[2]);

        // get all array elements using loop
        for (int i = 0; i < 3; i++) {
            System.out.println(marks[i]);
        }
    }


    // using user input
    public static void type2(int size) {
        Scanner sc = new Scanner(System.in);

        // declare array of name numbers
        int[] numbers = new int[size];

        // enter numbers of specific size
        System.out.print("Enter " + size + " numbers : ");
        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }

        // show entered numbers
        System.out.print("Numbers :");
        for (int i = 0; i < size; i++) {
            System.out.print(numbers[i] + " ");
        }
        sc.close();
    }

    public static void main(String[] args) {
        
        type1(); 
        
        type2(3);
        

       

    }
}
