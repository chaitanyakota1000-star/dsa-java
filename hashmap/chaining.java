import java.util.*;

public class chaining {
    // public static void main(String[] args) {
    // int size=10;
    // LinkedList<Integer> [] table =new LinkedList[size];

    // //intialize size
    // for(int i=0;i<size;i++){
    // table[i]=new LinkedList<>();
    // }

    // int keys[]={12,22,32,15,25};

    // for(int key:keys){
    // int index=key%size;
    // table[index].add(key);
    // }
    // for (int i = 0; i < size; i++) {
    // System.out.println(i + " -> " + table[i]);
    // }
    // we can use add for adding in linked list at end of the list
    // }

    static class Node {
        int key;
        int val;
        Node next;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    static Node table[];
    static int size = 0;
    static final double LOAD_FACTOR = 0.75;

    chaining(int capacity) {
        table = new Node[capacity];

    }

    static void put(int key, int value) {
        int index = hashing(key);
        if (table[index] == null) {
            Node newNode = new Node(key, value);
            table[index] = newNode;
            size++;
            return;
        }
        Node curr = table[index];
        while (curr != null) {
            if (curr.key == key) {
                curr.val = value;
                return;
            }
            curr = curr.next;
        }
        Node newNode = new Node(key, value);
        newNode.next = table[index];
        table[index] = newNode;
        size++;
        if ((double) (size / table.length) > LOAD_FACTOR) {
            rehashing();
        }
    }

    static void rehashing() {
        Node old_table[] = table;
        table = new Node[old_table.length * 2];
        size = 0;
        for (Node head : old_table) {
            Node curr = head;
            while (curr != null) {
                put(curr.key, curr.val);
                curr = curr.next;
            }
        }
    }

    static int hashing(int value) {
        return value % table.length;
    }

    static int get(int key) {
        int index = hashing(key);
        Node curr = table[index];
        while (curr != null) {
            if (curr.key == key) {
                return curr.val;
            }
            curr = curr.next;
        }
        return -1;
    }

    static int remove(int key) {
        int index = hashing(key);
        Node curr = table[index];
        if (curr == null) {
            return -1;
        }
        if (curr.key == key) {
            int removed = curr.val;
            table[index] = curr.next;
            size--;
            return removed;

        }
        while (curr != null && curr.next != null) {
            if (curr.next.key == key) {
                break;
            }
            curr = curr.next;
        }

        if (curr.next == null) {
            return -1;// not found
        }
        int removed = curr.next.val;
        curr.next = curr.next.next;
        size--;
        return removed;
    }

    static boolean containsKey(int key) {
        int index = hashing(key);
        Node curr = table[index];
        while (curr != null) {
            if (curr.key == key) {
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    static void display() {
        for (int i = 0; i < table.length; i++) {
            System.out.print(i + " -> ");
            Node curr = table[i];
            while (curr != null) {
                System.out.print("(" + curr.key + ", " + curr.val + ")->");
                curr = curr.next;
            }
            System.out.println("null");
        }
    }

    public static void main(String[] args) {
        chaining map = new chaining(10);

        map.put(12, 100);
        map.put(22, 200);
        map.put(32, 300);

        System.out.println(map.containsKey(22)); // true

        map.remove(22);

        System.out.println(map.containsKey(22)); // false

        display();
    }
}
