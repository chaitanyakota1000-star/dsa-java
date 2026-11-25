package linked_list.circular_linked_list;

import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

class circular_ll {
    Node head;
    Node curr;

    public void circular(int n, Scanner sc) {

        for (int i = 0; i < n; i++) {
            System.out.println("enter the value of temp");
            Node temp = new Node(sc.nextInt());
            if (head == null) {
                head = temp;
                curr = temp;
            } else {
                curr.next = temp;
                curr = curr.next;
            }
        }
        if (curr.next == null) {
            curr.next = head;
        }
    }

    public void display() {

        if (head == null) {
            System.out.println("circular linked list is null");
            return;
        }
        Node now = head;
        do {
            System.out.print(now.data + " ");
            now = now.next;

        } while (now != head);
    }

    public void insertion(int n, int key) {
        Node temp = new Node(key);
        if (head == null) {
            System.out.println("circular linked list is empty");
            return;
        }
        Node now = head;
        if (n == 1) {
            temp.next = now;
            curr.next = temp;
            head = temp;
            return;
        }

        for (int i = 1; i < n - 1; i++) {
            now = now.next;
            if (now == head) {
                System.out.println("invalid position");
                return;
            }
        }
        temp.next = now.next;
        now.next = temp;
        if (curr == now) {
            curr = temp;
        }

    }

    public void deletion(int n) {
        if (head == null) {
            System.out.println("there is not linked list");
            return;
        }
        if (curr.next == head) {
            curr = null;
            head = null;
            return;
        }

        Node now = head;
        for (int i = 1; i < n - 1; i++) {
            now = now.next;
            if (now == head) {
                System.out.println("invalid deleteion");
                return;
            }
        }
        if (now.next == head) {
            System.out.println("value not found");
            return;
        }
        if (now.next == curr) {
            curr = now;
        }
        now.next = now.next.next;
    }
}

public class circular_list {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        circular_ll l = new circular_ll();
        l.circular(4, sc);
        l.insertion(5, 45);
        l.display();

    }

}
