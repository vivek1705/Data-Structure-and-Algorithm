 package Queue;
import java.util.Scanner;

public class QueueUsingArray {

    // Declare static variables for the queue, its size, and the front and rear indices
    static int[] queue;
    static int front = -1, rear = -1, max, num;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Prompt user to enter the size of the queue
        System.out.print("Enter size: ");
        max = sc.nextInt();
        queue = new int[max];  // Initialize the queue array with the given size

        int choice;
        // Display the menu and perform queue operations based on user choice
        do {
            System.out.println("Queue Operations:");
            System.out.println("1. ENQUEUE");
            System.out.println("2. DEQUEUE");
            System.out.println("3. DISPLAY");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            // Perform operations based on the user's choice
            switch (choice) {
                case 1:
                    enqueue();  // Call enqueue method to add element to the queue
                    break;

                case 2:
                    dequeue();  // Call dequeue method to remove element from the queue
                    break;

                case 3:
                    display();  // Call display method to show elements of the queue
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

    // Method to add an element to the queue
    public static void enqueue() {
        if (rear == max - 1) {
            System.out.println("Queue Overflow.");  // Check if the queue is full
        } else {
            System.out.print("Enter Element to Enqueue: ");
            num = sc.nextInt();
            if (front == -1) front = 0;  // Set front to 0 if queue was empty
            rear++;  // Increment rear index
            queue[rear] = num;  // Add element to the rear of the queue
        }
    }

    // Method to remove an element from the queue
    public static void dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue Underflow.");  // Check if the queue is empty
        } else {
            System.out.println("Dequeued element is: " + queue[front]);  // Display the dequeued element
            front++;  // Increment front index
            if (front > rear) {  // Reset the queue if it becomes empty
                front = rear = -1;
            }
        }
    }

    // Method to display elements of the queue
    public static void display() {
        if (front == -1) {
            System.out.println("Queue is empty.");  // Check if the queue is empty
        } else {
            System.out.print("Elements in Queue: ");
            for (int i = front; i <= rear; i++) {  // Iterate from front to rear of the queue
                System.out.print(queue[i] + " ");  // Print each element
            }
            System.out.println();
        }
    }
}
