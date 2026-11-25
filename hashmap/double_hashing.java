import java.util.*;

public class double_hashing {
    static int[] table;
    static int capacity;
    static int size = 0;
    // static int Q = 5;// prime number
    static int Q = findQ(capacity);

    double_hashing(int capacity) {
        this.capacity = capacity;
        table = new int[capacity];
        Arrays.fill(table, -1);// intially all are -1
    }

    static int hash1(int key) {
        return key % table.length;
    }

    static int hash2(int key) {
        return Q - (key % Q);
    }

    static boolean put(int key) {
        int index = hash1(key);
        int step = hash2(key);
        for (int i = 0; i < capacity; i++) {
            int probe = (int) (index + (long) i * step) % capacity;
            if (table[probe] == key) {
                return false;
            }
            if (table[probe] == -1) {
                table[probe] = key;
                size++;
                return true;
            }
        }
        return false;
    }

    static int findQ(int capacity) {
        for (int q = capacity - 1; q >= 0; q--) {
            if (is_prime(q)) {
                return q;
            }
        }
        return -1;// No prime smaller than capacity
    }

    static boolean is_prime(int x) {
        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }

    static boolean containsKey(int key) {
        int index = hash1(key);
        int step = hash2(key);
        for (int i = 0; i < capacity; i++) {
            int probe = (int) (index + (long) step * (i)) % capacity;
            if (table[probe] == -1) {
                return false;
            }
            if (table[probe] == key) {
                return true;
            }
        }
        return true;
    }

    static void display() {
        System.out.println(Arrays.toString(table));
    }

    public static void main(String[] args) {
        double_hashing map = new double_hashing(7);

        map.put(10);
        map.put(17);
        map.put(24);

        display();

        System.out.println(map.containsKey(17)); // true
        System.out.println(map.containsKey(30)); // false
    }
}
