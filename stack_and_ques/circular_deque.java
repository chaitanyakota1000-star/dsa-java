package stack_and_ques;

class circular {
    protected int data[];
    private static int default_size = 10;
    int front = 0;
    int rear = -1;
    int size = 0;

    public circular() {
        this(default_size);
    }

    public circular(int size) {
        data = new int[size];
    }

    // insertion at fronth
    public boolean insertion_at_front(int value) {
        if (is_full()) {
            return false;
        }
        if (is_empty()) {
            front = 0;
            rear = 0;
            data[front] = value;
            size++;
            return true;
        }
        front = (front - 1 + data.length) % data.length;
        data[front] = value;
        size++;
        return true;

    }

    // insertion at rear
    public boolean insertion_at_rear(int value) {
        if (is_full()) {
            return false;
        }
        if (is_empty()) {
            front = 0;
            rear = 0;
            data[front] = value;
            size++;
            return true;
        }
        rear = (rear + 1) % data.length;
        data[rear] = value;
        size++;
        return true;
    }

    // deletion at front
    public int deletion_at_rear() {
        int remove = data[rear];
        rear = (rear - 1 + data.length) % data.length;
        size--;
        return remove;
    }

    public int deletion_at_front() {
        int remove = data[front];
        front = (front + 1) % data.length;
        size--;
        return remove;
    }

    public boolean is_empty() {
        return size == 0;
    }

    public boolean is_full() {
        return size == data.length;
    }
}

public class circular_deque {

}
