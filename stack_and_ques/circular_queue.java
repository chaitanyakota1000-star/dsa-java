package stack_and_ques;

class circular {
    protected int[] data;
    private static int default_size = 10;
    int fronth = 0;
    int end = 0;
    int size = 0;

    public circular() {
        this(default_size);
    }

    public circular(int size) {
        data = new int[size];
    }

    public boolean insert(int value) {
        if (is_full()) {
            return false;
        }
        data[end++] = value;
        end = end % data.length;
        size++;
        return true;
    }

    public boolean is_full() {
        return size == data.length;
    }

    public boolean is_empty() {
        return size == 0;
    }

    public int deletion() throws Exception {
        if (is_empty()) {
            throw new Exception("empty");
        }
        int removed = data[fronth++];
        size--;
        fronth = fronth % data.length;
        return removed;
    }

    public void display() {
        for (int i = fronth; i < data.length; i++) {
            System.out.println(data[i]);
            i = (i + 1) % data.length;
        }
    }
}

public class circular_queue {

}
