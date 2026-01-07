import java.util.Scanner;

public class StackUsingArray {

    // Declare static variables for the stack, its size, and the top index
    static int[] stack;
    static int n, top = -1;
    
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Prompt user to enter the size of the stack
        System.out.print("Enter size: ");
        n = sc.nextInt();
        stack = new int[n];  // Initialize the stack array with the given size

        int choice;
        // Display the menu and perform stack operations based on user choice
        do {
            System.out.println("Stack Operations:");
            System.out.println("1. PUSH");
            System.out.println("2. POP");
            System.out.println("3. DISPLAY");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            // Perform operations based on the user's choice
            switch (choice) {
                case 1:
                    push();  // Call push method to add element to the stack
                    break;

                case 2:
                    pop();  // Call pop method to remove element from the stack
                    break;

                case 3:
                    display();  // Call display method to show elements of the stack
                    break;

                case 4:
                    System.out.println("Exit.");  // Exit the loop and terminate the program
                    break;

                default:
                    System.out.println("Invalid choice.");  // Handle invalid choice
                    break;
            }
        } while (choice != 4);  // Continue loop until user chooses to exit

        sc.close();  // Close the scanner
    }

    // Method to add an element to the stack
    public static void push() {
        if (top >= n - 1) {
            System.out.println("Overflow.");  // Check if the stack is full
        } else {
            System.out.print("Enter Element to Push: ");
            int element = sc.nextInt();
            top++;  // Increment top index
            stack[top] = element;  // Add element to the top of the stack
        }
    }

    // Method to remove an element from the stack
    public static void pop() {
        if (top < 0) {
            System.out.println("Underflow.");  // Check if the stack is empty
        } else {
            System.out.println("Popped element is: " + stack[top]);  // Display the popped element
            top--;  // Decrement top index
        }
    }

    // Method to display elements of the stack
    public static void display() {
        if (top >= 0) {
            System.out.print("Elements in Stack: ");
            for (int i = top; i >= 0; i--) {  // Iterate from top to bottom of the stack
                System.out.print(stack[i] + " ");  // Print each element
            }
            System.out.println();
        } else {
            System.out.println("Stack is empty.");  // Display message if stack is empty
        }
    }
}
