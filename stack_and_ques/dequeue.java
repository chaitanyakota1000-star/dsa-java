package stack_and_ques;

class Deq {

    protected int[] data;
    int front = -1;
    int rear = -1;
    int size = 0;
    private static final int DEFAULT_SIZE = 10;

    public Deq() {
        this(DEFAULT_SIZE);
    }

    public Deq(int size) {
        data = new int[size];
    }

    // Insert at Front
    public boolean insertion_at_front(int value) {

        if (is_full()) {
            return false;
        }

        if (is_empty()) {
            front = rear = 0;
            data[front] = value;
            size++;
            return true;
        }

        if (front == 0) {
            System.out.println("Insertion at front not possible");
            return false;
        }

        data[--front] = value;
        size++;

        return true;
    }

    // Insert at Rear
    public boolean insertion_at_rear(int value) {

        if (is_full()) {
            return false;
        }

        if (is_empty()) {
            front = rear = 0;
            data[rear] = value;
            size++;
            return true;
        }

        data[++rear] = value;
        size++;

        return true;
    }

    // Delete Front
    public int deletion_at_front() throws Exception {

        if (is_empty()) {
            throw new Exception("Deque is Empty");
        }

        int remove = data[front];

        if (front == rear) {
            front = rear = -1;
        } else {
            front++;
        }

        size--;

        return remove;
    }

    // Delete Rear
    public int deletion_at_rear() throws Exception {

        if (is_empty()) {
            throw new Exception("Deque is Empty");
        }

        int remove = data[rear];

        if (front == rear) {
            front = rear = -1;
        } else {
            rear--;
        }

        size--;

        return remove;
    }

    // Get Front
    public int get_front() throws Exception {

        if (is_empty()) {
            throw new Exception("Deque is Empty");
        }

        return data[front];
    }

    // Get Rear
    public int get_rear() throws Exception {

        if (is_empty()) {
            throw new Exception("Deque is Empty");
        }

        return data[rear];
    }

    public boolean is_empty() {
        return size == 0;
    }

    public boolean is_full() {
        return rear == data.length - 1;
    }
}

public class dequeue {

    public static void main(String[] args) throws Exception {

        Deq dq = new Deq(5);

        dq.insertion_at_rear(10);
        dq.insertion_at_rear(20);
        dq.insertion_at_rear(30);

        System.out.println("Front : " + dq.get_front());
        System.out.println("Rear  : " + dq.get_rear());

        System.out.println("Deleted Front : " + dq.deletion_at_front());
        System.out.println("Deleted Rear  : " + dq.deletion_at_rear());

        System.out.println("Front : " + dq.get_front());
        System.out.println("Rear  : " + dq.get_rear());
    }
}