package assignment_dsa.stacks;

import java.util.*;

public class q2 {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static class Stack {
        Node head;
        Node tail;

        void push(int val) {
            Node node = new Node(val);
            if (head == null) {
                head = node;
                tail = node;
            } else {
                node.next = head;
                head = node;
            }
        }

        int pop() {
            if (head == null) {
                return -1;
            }
            if (head.next == null) {
                head = null;
                return head.data;
            }
            head = head.next;
            if (head == null) {
                tail = null;
            }
            return head.data;
        }

        void merge(Stack second) {
            if (head == null) {
                head = second.head;
                tail = second.tail;
            } else if (second.head != null) {
                tail.next = second.head;
                tail = second.tail;

            }
        }

        void display() {

            Node temp = head;

            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        Stack s1 = new Stack();
        Stack s2 = new Stack();

        for (int i = 0; i < n; i++) {
            s1.push(sc.nextInt());
        }
        for (int j = 0; j < m; j++) {
            s2.push(sc.nextInt());
        }
        s1.merge(s2);

        s1.display();

    }
}
