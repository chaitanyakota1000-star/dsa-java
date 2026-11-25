package linked_list;

import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

class insertion_node {
    Node head;

    // create a link_list
    void create(int n, Scanner sc) {
        Node curr = head;
        for (int i = 0; i < n; i++) {
            System.out.println("enter the value of data");
            Node temp = new Node(sc.nextInt());

            if (head == null) {
                head = temp;
                curr = head;
            } else {
                curr.next = temp;
                curr = temp;
            }
        }
    }

    // insertion at first element
    void insertion_first(int x) {
        Node temp = new Node(x);

        if (head == null) {
            head = temp;
            return;
        }

        temp.next = head;
        head = temp;
    }

    // insertion at end
    void insertion_end(int x) {
        Node temp = new Node(x);
        Node curr = head;
        if (head == null) {
            head = temp;
            return;
        }
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = temp;
    }

    // insertion at middle
    void insertion_middle(int x, int position) {
        Node temp = new Node(x);
        if (position == 0) {
            insertion_first(x);
            return;
        }
        Node curr = head;
        for (int i = 0; i < position - 1; i++) {

            if (curr == null) {
                System.out.println("invalid position");
                return;
            }
            curr = curr.next;
        }
        if (curr == null) {
            System.out.println("invalid postion");
            return;
        }
        temp.next = curr.next;
        curr.next = temp;

    }

    void insert_after_data(int target_data, int x) {
        Node temp = new Node(x);
        Node curr = head;
        if (head == null) {
            System.out.println("Data not found");
            return;
        }
        while (curr != null && curr.data != target_data) {
            curr = curr.next;
        }
        if (curr == null) {
            System.out.println("data not found");
            return;
        }
        temp.next = curr.next;
        curr.next = temp;
    }

    void insert_before_data(int target_data, int x) {
        Node temp = new Node(x);
        Node curr = head;
        if (head == null) {
            System.out.println("the linklist is null");
            return;
        }
        if (head.data == target_data) {
            temp.next = head;
            head = temp;
            return;
        }
        while (curr.next != null && curr.next.data != target_data) {
            curr = curr.next;
        }
        if (curr.next == null) {
            System.out.println("target element not found");
            return;
        }
        temp.next = curr.next;
        curr.next = temp;

    }

    // display the data
    void display() {
        Node curr = head;
        while (curr != null) {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }

    // delete at first
    void delete_first() {
        if (head == null) {
            System.out.println("the linked list is null");
            return;
        }
        head = head.next;
    }

    // delete at end
    void delete_end() {

        if (head == null) {
            System.out.println("linked list is null");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node curr = head;
        while (curr.next.next != null) {
            curr = curr.next;
        }
        curr.next = null;
    }

    // delete at middle
    void deletion_middle(int position) {
        if (head == null) {
            System.out.println("linked list is null");
            return;
        }
        if (position == 0) {
            head = head.next;
            return;
        }
        Node curr = head;
        for (int i = 0; i < position - 1; i++) {
            if (curr.next == null || curr == null) {
                System.out.println("invalid position");
                return;
            }
            curr = curr.next;
        }
        curr.next = curr.next.next;
    }

    // deletion with element data
    void delete_data(int target_data) {
        if (head == null) {
            System.out.println("linked list is null");
            return;
        }
        if (head.data == target_data) {
            head = head.next;
            return;
        }
        Node curr = head;
        while (curr.next != null && curr.next.data != target_data) {

            curr = curr.next;
        }
        if (curr.next == null) {
            System.out.println("element is not found");
            return;
        }
        curr.next = curr.next.next;
    }

    // deletion before the given node
    void delete_delete(int target_data) {
        if (head == null) {
            System.out.println("linked list is empty");
            return;
        }
        if (head.next == null) {
            System.out.println("deletion is not possible");
            return;
        }
        if (head.data == target_data) {
            System.out.println("there is no data before the target data");
            return;
        }
        if (head.next.data == target_data) {
            head = head.next;
            return;
        }
        Node curr = head;
        while (curr.next != null && curr.next.next != null && curr.next.next.data != target_data) {
            curr = curr.next;
        }
        if (curr.next == null || curr.next.next == null) {
            System.out.println("data not found");
            return;
        }
        curr.next = curr.next.next;
    }

    // deletion after the target found
    void deletion_after(int target_data) {
        if (head == null) {
            System.out.println("linked list is empty");
            return;
        }
        /*
         * if(head.data==target_data && head.next==null){
         * System.out.println("there is no element found after the element found");
         * return;
         * }
         * if(head.data==target_data && head.next!=null && head.next.next==null) {
         * head=head.next;
         * return;
         * }
         * if(head.data==target_data && head.next!=null && head.next.next!=null){
         * head.next=head.next.next;
         * return;
         * }
         */
        Node curr = head;
        while (curr != null && curr.data != target_data) {
            curr = curr.next;
        }
        if (curr.next == null || curr == null) {
            System.out.println("deletion is impposible");
            return;
        }

        curr.next = curr.next.next;
    }

    void search(int target_data) {
        int count = 1;
        if (head == null) {
            System.out.println("no data find");
            return;
        }
        if (head.data == target_data) {
            System.out.println("target found at count: " + count);
            return;
        }
        Node curr = head;
        while (curr != null && curr.data != target_data) {
            curr = curr.next;
            count++;
        }
        if (curr == null) {
            System.out.println("element is not found");
            return;
        }
        System.out.println("target is found at postion:" + count);
    }

    void length() {
        Node curr = head;
        int count = 0;
        while (curr != null) {
            curr = curr.next;
            count++;
        }
        System.out.println("length of the linked list is : " + count);
    }

    boolean isEmpty() {
        if (head == null) {
            return true;// empty
        } else {
            return false;
        }
    }

    void clear() {
        if (head == null) {
            System.out.println("linked list is empty nothing there to clear");
            return;
        }
        head = null;
        System.out.println("linked list is cleared");
    }

    void reverse() {
        Node curr = head;
        Node prev = null;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;// move pointers
            curr = next;
        }
        head = prev;// at the last node it becomes the head
    }

    void middle() {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println("middle element is : " + slow.data);
    }

    boolean is_cycle() {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) {
                return true;
            }
        }
        return false;
    }

    Node sort_ll(Node head) {

        if (head == null || head.next == null) {
            return head;
        }
        Node middle = find_middle(head);
        Node left = head;
        Node right = middle.next;
        middle.next = null;
        left = sort_ll(left);
        right = sort_ll(right);

        return merge(left, right);
    }

    Node merge(Node left, Node right) {
        if (left == null) {
            return right;
        }
        if (right == null) {
            return left;
        }
        if (left.data <= right.data) {
            left.next = merge(left.next, right);
            return left;
        } else {
            right.next = merge(left, right.next);
            return right;
        }
    }

    Node find_middle(Node head) {
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}

public class p_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    }
}
