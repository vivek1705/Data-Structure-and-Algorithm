package LinkedList;

import java.util.Scanner;

public class DoubleLinkedList {
    // creation of node
    static class Node {
        int data;
        Node next;
        Node prev;

        // create constructor
        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    // create head
    Node head = null;

    // function to create linked list
    public void create() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter data: ");
        int data = sc.nextInt();

        // create object for node class to pass data to constructor
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.prev = temp;
        }
        System.out.println("Node inserted.");
        sc.close();
    }

    // function to delete a node with a given value
    public void delete(int value) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;

        // If the node to be deleted is the head
        if (temp != null && temp.data == value) {
            head = temp.next;
            if (head != null) {
                head.prev = null;
            }
            System.out.println("Node deleted.");
            return;
        }

        // Search for the node to be deleted
        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        // If the node was not found
        if (temp == null) {
            System.out.println("Node not found.");
            return;
        }

        // If the node to be deleted is in the middle or at the end
        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }
        if (temp.prev != null) {
            temp.prev.next = temp.next;
        }
        System.out.println("Node deleted.");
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
        DoubleLinkedList DLL = new DoubleLinkedList();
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
                    DLL.create();
                    break;

                case 2:
                    System.out.print("Enter value to delete: ");
                    int value = sc.nextInt();
                    DLL.delete(value);
                    break;

                case 3:
                    System.out.print("Linked List: ");
                    DLL.display();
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
