package linked_list;

import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

class Method {
    Node head = null;
    Node curr = null;

    // create a linked list
    public void create(int n, Scanner y) {

        for (int i = 0; i < n; i++) {
            System.out.println("enter the value of data: ");
            int x = y.nextInt();
            Node temp = new Node(x);
            if (head == null) {
                head = temp;
                curr = temp;
            } else {
                curr.next = temp;
                curr = curr.next;
            }
        }
    }

    // insert
    public void insert(int position, int y) {
        Node new_element = new Node(y);

        // insert at begging
        if (position == 1) {
            new_element.next = head;
            head = new_element;
            return;
        }

        Node temp = head;
        Node curr = head;

        for (int i = 1; i < position - 1; i++) {
            temp = temp.next;

        }
        Node next_element = temp.next;
        temp.next = new_element;
        new_element.next = next_element;
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    //nth node from the end
    void nth_node(int n){
        Node slow=head;
        Node fast=head;

        for(int i=0;i<n;i++){
            if(fast==null){
                System.out.println("failed");
                return;
            }
            fast=fast.next;
        }

        while(fast!=null){
            slow=slow.next;
            fast=fast.next;
        }
        System.out.println(slow.data);
    }
}

class problem1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Method m = new Method();
        m.create(5, sc);
        m.insert(3, 25);
        m.display();
        sc.close();

    }

}
