package linked_list;

import java.util.*;

class DDNode {
    int data;
    DDNode prev;
    DDNode next;

    DDNode(int data) {
        this.data = data;
    }
}

class double_ll {
    DDNode head;
    DDNode prev;
    DDNode tail;

    public void create(int n, Scanner sc) {
        System.out.println("enter the value of node");

        for (int i = 0; i < n; i++) {
            DDNode temp = new DDNode(sc.nextInt());
            if (head == null) {
                head = temp;
                tail = temp;
            } else {
                tail.next = temp;
                temp.prev = tail;
                tail = temp;
            }
        }

    }

    public void display_forward() {
        DDNode curr = head;
        while (curr != null) {
            System.out.print(curr.data + "<-> ");
            curr = curr.next;
        }
        System.out.println();
    }

    public void display_backward() {
        DDNode now = tail;
        while (now != null) {
            System.out.print(now.data + "<->");
            now = now.prev;
        }
        System.out.println();
    }

    // insertion things
    public void insertion_first(int value) {
        // insertion at start
        DDNode temp = new DDNode(value);

        if (head == null) {
            head = temp;
            tail = temp;
            return;
        }

        temp.next = head;
        head.prev = temp;
        head = temp;
    }

    public void insertion_end(int value) {
        DDNode temp = new DDNode(value);

        if (head == null) {
            head = temp;
            tail = temp;
            return;
        }
        tail.next = temp;
        temp.prev = tail;
        tail = temp;
    }

    public void insertion_middle(int n, int value) {
        DDNode temp = new DDNode(value);

        if (head == null) {
            System.out.println("linked list is empty");
            return;
        }
        if (n == 1) {
            temp.next = head;
            head.prev = temp;
            head = temp;
            return;
        }
        DDNode curr = head;
        for (int i = 1; i < n - 1; i++) {
            curr = curr.next;
            if (curr == null) {
                System.out.println("insertion is not possible");
                return;
            }
        }
        if (curr.next == null) {
            System.out.println("there is no such position");
            return;
        }
        temp.next = curr.next;
        temp.prev = curr;
        curr.next.prev = temp;
        curr.next = temp;

    }

    // deletion things
    public void deletion(int n) {
        if (head == null) {
            System.out.println("linked list is empty");
            return;
        }
        if (n == 1) {
            if (head == tail) {
                head = null;
                tail = null;
                return;
            }
            head.next.prev = null;
            head = head.next;
            return;

        }
        DDNode curr = head;
        for (int i = 1; i < n - 1 && curr != null; i++) {
            curr = curr.next;

        }
        if (curr == tail) {

            curr.prev.next = null;
            tail = curr.prev;
            return;
        }
        curr.prev.next = curr.next;
        curr.next.prev = curr.prev;

    }

    public void reverse() {
        if (head == null) {
            System.out.println("linked list is empty");
            return;
        }
        if (head.next == null) {
            System.out.println("reversion is not possible because element is only one ");
            return;
        }
        DDNode curr = head;
        DDNode temp = null;

        while (curr != null) {
            temp = curr.prev;
            curr.prev = curr.next;
            curr.next = temp;

            // move current to next but next swap
            curr = curr.prev;
        }
        head = tail;
        tail = temp;

    }

}

public class double_linked_list {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double_ll l = new double_ll();
        l.create(5, sc);

        l.display_forward();
        l.insertion_first(5);
        l.display_forward();

        l.insertion_end(60);
        l.display_forward();

        l.insertion_middle(3, 25);
        l.display_forward();

        l.deletion(4);
        l.display_forward();

    }

}
