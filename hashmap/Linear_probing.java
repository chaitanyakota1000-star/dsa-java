import java.util.*;

public class Linear_probing {
    static int[] table;
    static int size = 0;
    static int capacity;

    Linear_probing(int capacity) {
        this.capacity = capacity;
        table = new int[capacity];
        Arrays.fill(table, -1);
    }

    static int hashing(int key) {
        return key % table.length;
    }

    static boolean put(int key) {
        if (size == capacity) {
            System.out.println("we cant do anything");
            return false;
        }
        int index = hashing(key);
        for (int i = 0; i < capacity; i++) {
            int prob = (index + i) % capacity;// because after checking all the left elements they are empty or not it
                                              // will move to left side to check with this
            if (table[prob] == key) {
                return true;
            }
            if (table[prob] == -1) {
                table[prob] = key;
                size++;
                return true;
            }
        }
        return false;
    }
}
