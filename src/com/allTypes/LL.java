package com.allTypes;

public class LL {
    // Structure of the linked list
    static class Node {
        int data;
        Node next;

        Node(int x)
        {
            data = x;
            next = null;
        }
    }
    static Node head = null;

    // Function to return the head pointer
// of the created linked list
    static Node CreateLinkedList()
    {
        Node first = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);
        Node fourth = new Node(4);

        head = first;

        // 1.2.3.4
        first.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = null;

        return head;
    }

    // Function to print the linked list
    static void printLinkedList(Node head)
    {
        Node temp = head;

        // Traversing linked list
        while (temp!=null) {
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }
    }

    // Driver Code
    public static void main(String[] args)
    {
        Node head = CreateLinkedList();
        printLinkedList(head);
    }
}
