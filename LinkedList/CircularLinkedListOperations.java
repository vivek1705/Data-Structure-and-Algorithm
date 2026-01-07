package LinkedList;
import java.util.Scanner;
public class CircularLinkedListOperations {

    // Node class represents each element in the circular linked list
    class Node {
        int data; // Data part of the node
        Node next; // Pointer to the next node

        // Constructor to initialize the node with data
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head = null; // Head of the circular linked list

    // Method to insert a node at the beginning of the circular linked list
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data); // Create a new node with the given data
        if (head == null) {
            head = newNode;
            newNode.next = head; // Point the new node to itself
        } else {
            Node current = head;
            while (current.next != head) {
                current = current.next; // Traverse to the last node
            }
            newNode.next = head; // Point the new node to the current head
            head = newNode; // Update the head to the new node
            current.next = head; // Point the last node to the new head
        }
    }

    // Method to insert a node at the end of the circular linked list
    public void insertAtEnd(int data) {
        Node newNode = new Node(data); // Create a new node with the given data
        if (head == null) {
            head = newNode;
            newNode.next = head; // Point the new node to itself
        } else {
            Node current = head;
            while (current.next != head) {
                current = current.next; // Traverse to the last node
            }
            current.next = newNode; // Point the last node to the new node
            newNode.next = head; // Point the new node to the head
        }
    }

    // Method to insert a node at a specific position in the circular linked list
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
        Node current = head;
        int currentPosition = 1;

        // Traverse to the position where the new node will be inserted
        while (currentPosition < position - 1 && current.next != head) {
            current = current.next;
            currentPosition++;
        }

        if (current.next == head && currentPosition < position - 1) {
            System.out.println("Position out of range."); // Position is beyond the list length
            return;
        }

        newNode.next = current.next; // Point the new node to the next node
        current.next = newNode; // Point the current node to the new node
    }

    // Method to delete a node from the beginning of the circular linked list
    public void deleteAtBeginning() {
        if (head == null) {
            System.out.println("Circular Linked List is empty."); // Check if the list is empty
            return;
        }

        if (head.next == head) {
            head = null; // If there is only one node, set head to null
        } else {
            Node current = head;
            while (current.next != head) {
                current = current.next; // Traverse to the last node
            }
            head = head.next; // Move head to the next node
            current.next = head; // Point the last node to the new head
        }
    }

    // Method to delete a node from the end of the circular linked list
    public void deleteAtEnd() {
        if (head == null) {
            System.out.println("Circular Linked List is empty."); // Check if the list is empty
            return;
        }

        if (head.next == head) {
            head = null; // If there is only one node, set head to null
        } else {
            Node current = head;
            Node prev = null;
            while (current.next != head) {
                prev = current;
                current = current.next; // Traverse to the last node
            }
            prev.next = head; // Point the second last node to the head
        }
    }

    // Method to delete a node from a specific position in the circular linked list
    public void deleteAtPosition(int position) {
        if (position <= 0) {
            System.out.println("Invalid position."); // Invalid position check
            return;
        }

        if (position == 1) {
            deleteAtBeginning(); // If position is 1, delete from the beginning
            return;
        }

        Node current = head;
        Node prev = null;
        int currentPosition = 1;

        // Traverse to the position to delete the node
        while (currentPosition < position && current.next != head) {
            prev = current;
            current = current.next;
            currentPosition++;
        }

        if (current.next == head && currentPosition < position) {
            System.out.println("Position out of range."); // Position is beyond the list length
            return;
        }

        prev.next = current.next; // Point the previous node to the next node, removing the current node
    }

    // Method to display the elements of the circular linked list
    public void display() {
        if (head == null) {
            System.out.println("Circular Linked List is empty."); // Check if the list is empty
            return;
        }

        Node current = head; // Start from the head
        System.out.println("Circular Linked List Elements:");
        do {
            System.out.println(current.data); // Print each node's data
            current = current.next; // Move to the next node
        } while (current != head); // Continue until we circle back to the head
    }

    // Main method to run the circular linked list operations
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner for user input
        CircularLinkedListOperations linkedList = new CircularLinkedListOperations(); // Create linked list object
        int choice;

        // Menu-driven program for circular linked list operations
        do {
            System.out.println("Circular Linked List Operations:");
            System.out.println("1. Insert at Beginning");
            System.out.println("2. Insert at End");
            System.out.println("3. Insert at Position");
            System.out.println("4. Delete at Beginning");
            System.out.println("5. Delete at End");
            System.out.println("6. Delete at Position");
            System.out.println("7. Display");
            System.out.println("8. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Element to Insert at Beginning: ");
                    int elementBeginning = sc.nextInt();
                    linkedList.insertAtBeginning(elementBeginning);
                    break;

                case 2:
                    System.out.print("Enter Element to Insert at End: ");
                    int elementEnd = sc.nextInt();
                    linkedList.insertAtEnd(elementEnd);
                    break;

                case 3:
                    System.out.print("Enter Element to Insert: ");
                    int element = sc.nextInt();
                    System.out.print("Enter Position: ");
                    int position = sc.nextInt();
                    linkedList.insertAtPosition(element, position);
                    break;

                case 4:
                    linkedList.deleteAtBeginning();
                    break;

                case 5:
                    linkedList.deleteAtEnd();
                    break;

                case 6:
                    System.out.print("Enter Position to Delete: ");
                    int deletePosition = sc.nextInt();
                    linkedList.deleteAtPosition(deletePosition);
                    break;

                case 7:
                    linkedList.display();
                    break;

                case 8:
                    System.out.println("Exiting.");
                    break;

                default:
                    System.out.println("Invalid choice."); // Handle invalid menu choices
                    break;
            }
        } while (choice != 8); // Continue until user chooses to exit

        sc.close(); // Close the scanner
    }
}
