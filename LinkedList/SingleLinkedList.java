package LinkedList;

import java.util.Scanner;

public class SingleLinkedList {
    
    // creation of node
    static class Node 
    {
        int data;
        Node next;

        // create constructor
        Node(int data) 
        {
            this.data = data;
            this.next = null;
        }
    }

    // create head
    Node head = null;

    // function to create linked list
    public void create() {
        int data;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter data: ");
        data = sc.nextInt();

        // create object for node class to pass data to constructor
        Node newNode = new Node(data);
        
        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        System.out.println("Node inserted.");
        sc.close();
    }

    // function to delete a node with a given value
    public void delete(int value) {
        if (head == null) {
            System.out.println("List is empty. Cannot delete.");
            return;
        }

        // if the node to be deleted is the head
        if (head.data == value) {
            head = head.next;
            System.out.println("Node with value " + value + " deleted.");
            return;
        }

        // iterate through the list to find the node to delete
        Node previous = null;
        Node current = head;

        while (current != null && current.data != value) {
            previous = current;
            current = current.next;
        }

        // if the value is found, delete the node
        if (current != null) {
            previous.next = current.next;
            System.out.println("Node with value " + value + " deleted.");
        } else {
            // value is not found in the list
            System.out.println("Value " + value + " is not present in the list.");
        }
    }

    // function to display linked list
    public void display() {
        Node temp = head;
        if (head == null) {
            System.out.println("List is empty.");
        } else {
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    // main method
    public static void main(String[] args) {
        SingleLinkedList LL = new SingleLinkedList();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("1. Create");
            System.out.println("2. Delete");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    LL.create();
                    break;

                case 2:
                    System.out.print("Enter value to delete: ");
                    int value = sc.nextInt();
                    LL.delete(value);
                    break;

                case 3:
                    System.out.print("Linked List: ");
                    LL.display();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}

