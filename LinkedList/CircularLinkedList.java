package LinkedList;

import java.util.Scanner;

public class CircularLinkedList {
    // creation of node
    static class Node {
        int data;
        Node next;

        // create constructor
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // create head
    Node head = null;

    // function to create circular linked list
    public void create() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter data: ");
        int data = sc.nextInt();
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {
            Node temp = head;
            while (temp.next != head) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.next = head;
        }
        System.out.println("Node inserted.");
    }

    // function to delete a node with a given value
    public void delete(int value) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;
        Node prev = null;

        // If the node to be deleted is the head
        if (temp.data == value) {
            while (temp.next != head) {
                temp = temp.next;
            }
            if (temp == head) { // Only one node in the list
                head = null;
            } else {
                temp.next = head.next;
                head = head.next;
            }
            System.out.println("Node deleted.");
            return;
        }

        // Search for the node to be deleted
        do {
            prev = temp;
            temp = temp.next;
        } while (temp != head && temp.data != value);

        // If the node was not found
        if (temp == head) {
            System.out.println("Node not found.");
            return;
        }

        prev.next = temp.next;
        System.out.println("Node deleted.");
    }

    // function to display circular linked list
    public void display() {
        Node temp = head;
        if (head == null) {
            System.out.println("List is empty.");
        } else {
            do {
                System.out.print(temp.data + " ");
                temp = temp.next;
            } while (temp != head);
            System.out.println();
        }
    }

    // main method
    public static void main(String[] args) {
        CircularLinkedList CLL = new CircularLinkedList();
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
                    CLL.create();
                    break;

                case 2:
                    System.out.print("Enter value to delete: ");
                    int value = sc.nextInt();
                    CLL.delete(value);
                    break;

                case 3:
                    System.out.print("Circular Linked List: ");
                    CLL.display();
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


