package LinkedList;

import java.util.Scanner;

public class LinkedListOperations {

    // Node class represents each element in the linked list
    class Node {
        int data; // Data part of the node
        Node next; // Pointer to the next node

        // Constructor to initialize the node with data
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    Node head = null; // Head of the linked list

    // Method to insert a node at the beginning of the linked list
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data); // Create a new node with the given data
        newNode.next = head; // Point the new node to the current head
        head = newNode; // Update the head to the new node
    }

    // Method to insert a node at the end of the linked list
    public void insertAtEnd(int data) {
        Node newNode = new Node(data); // Create a new node with the given data
        if (head == null) {
            head = newNode; // If the list is empty, set head to the new node
            return;
        }

        Node current = head; // Start from the head
        while (current.next != null) {
            current = current.next; // Traverse to the end of the list
        }
        current.next = newNode; // Point the last node to the new node
    }

    // Method to insert a node at a specific position in the linked list
    public void insertAtPosition(int data, int position) {
        if (position <= 0) {
            System.out.println("Invalid position."); // Invalid position check
            return;
        }

        if (position == 1) {
            insertAtBeginning(data); // If position is 1, insert at the beginning
            return;
        }

        Node newNode = new Node(data); // Create a new node with the given data
        Node current = head; // Start from the head
        int currentPosition = 1;

        // Traverse to the position where the new node will be inserted
        while (currentPosition < position - 1 && current != null) {
            current = current.next;
            currentPosition++;
        }

        if (current == null) {
            System.out.println("Position out of range."); // Position is beyond the list length
            return;
        }

        newNode.next = current.next; // Point the new node to the next node
        current.next = newNode; // Point the current node to the new node
    }

    // Method to delete a node from the beginning of the linked list
    public void deleteAtBeginning() {
        if (head == null) {
            System.out.println("Linked List is empty."); // Check if the list is empty
            return;
        }

        head = head.next; // Move head to the next node
    }

    // Method to delete a node from the end of the linked list
    public void deleteAtEnd() {
        if (head == null) {
            System.out.println("Linked List is empty."); // Check if the list is empty
            return;
        }

        if (head.next == null) {
            head = null; // If there is only one node, set head to null
            return;
        }

        Node current = head; // Start from the head
        while (current.next.next != null) {
            current = current.next; // Traverse to the second last node
        }
        current.next = null; // Remove the last node
    }

    // Method to delete a node from a specific position in the linked list
    public void deleteAtPosition(int position) {
        if (position <= 0) {
            System.out.println("Invalid position."); // Invalid position check
            return;
        }

        if (position == 1) {
            deleteAtBeginning(); // If position is 1, delete from the beginning
            return;
        }

        Node current = head; // Start from the head
        Node prev = null; // Previous node pointer
        int currentPosition = 1;

        // Traverse to the position to delete the node
        while (currentPosition < position && current != null) {
            prev = current;
            current = current.next;
            currentPosition++;
        }

        if (current == null) {
            System.out.println("Position out of range."); // Position is beyond the list length
            return;
        }

        prev.next = current.next; // Point the previous node to the next node, removing the current node
    }

    // Method to display the elements of the linked list
    public void display() {
        if (head == null) {
            System.out.println("Linked List is empty."); // Check if the list is empty
            return;
        }

        Node current = head; // Start from the head
        System.out.print("Linked List Elements: ");
        while (current != null) {
            System.out.print(current.data +" "); // Print each node's data
            current = current.next; // Move to the next node
        }
        System.out.println( );
    }

    // Method to Search the elements from linked list
    public void search(int value) {
        Node current = head;    // Start from the head
        int position = 1;
        while (current != null) {
            if (current.data == value) {
                System.out.println("Element found at position : " +position);
                return;
            }
            current = current.next;     // Move to the next node
            position++;
        }
        System.out.println("Element is not found");
    }
    

    // Main method to run the linked list operations
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner for user input
        LinkedListOperations sll = new LinkedListOperations(); // Create linked list object
        int choice;

        // Menu-driven program for linked list operations
        do {
            System.out.println("Linked List Operations:");
            System.out.println("1. Insert at Beginning");
            System.out.println("2. Insert at End");
            System.out.println("3. Insert at Position");
            System.out.println("4. Delete at Beginning");
            System.out.println("5. Delete at End");
            System.out.println("6. Delete at Position");
            System.out.println("7. Display");
            System.out.println("8. Search");
            System.out.println("9. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Element to Insert at Beginning: ");
                    int elementBeginning = sc.nextInt();
                    sll.insertAtBeginning(elementBeginning);
                    break;

                case 2:
                    System.out.print("Enter Element to Insert at End: ");
                    int elementEnd = sc.nextInt();
                    sll.insertAtEnd(elementEnd);
                    break;

                case 3:
                    System.out.print("Enter Element to Insert: ");
                    int element = sc.nextInt();
                    System.out.print("Enter Position: ");
                    int position = sc.nextInt();
                    sll.insertAtPosition(element, position);
                    break;

                case 4:
                    sll.deleteAtBeginning();
                    break;

                case 5:
                    sll.deleteAtEnd();
                    break;

                case 6:
                    System.out.print("Enter Position to Delete: ");
                    int deletePosition = sc.nextInt();
                    sll.deleteAtPosition(deletePosition);
                    break;

                case 7:
                    sll.display();
                    break;

                case 8:
                    System.out.print("Enter Element to search: ");
                    int searchElement = sc.nextInt();
                    sll.search(searchElement);
                    break;
                
                case 9:
                    System.out.println("Exiting.");
                    break;

                default:
                    System.out.println("Invalid choice."); // Handle invalid menu choices
                    break;
            }
        } while (choice != 9); // Continue until user chooses to exit

        sc.close(); // Close the scanner
    }
}