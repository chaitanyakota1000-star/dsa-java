public class deque {
    int[] arr;
    int fronth;
    int rear;
    int size;
    int capacity;

    deque(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        fronth = 0;
        rear = -1;
        size = 0;
    }

    void insertionFronth(int val) {
        if (size == capacity) {
            System.out.println("deque is full");
            return;
        }

        if (size == 0) {
            fronth = 0;
            rear = 0;
        } else {
            fronth = (fronth - 1 + capacity) % capacity;
        }

        arr[fronth] = val;
        size++;
    }

    void insertionrear(int val) {
        if (size == capacity) {
            System.out.println("deque is full");
            return;
        }

        if (size == 0) {
            fronth = 0;
            rear = 0;
        } else {
            rear = (rear + 1) % capacity;
        }

        arr[rear] = val;
        size++;
    }

    int deletionfronth() {
        if (size == 0) {
            System.out.println("deque is empty");
            return -1;
        }

        int removed = arr[fronth];

        if (size == 1) {
            fronth = 0;
            rear = -1;
        } else {
            fronth = (fronth + 1) % capacity;
        }

        size--;
        return removed;
    }

    int deletionrear() {
        if (size == 0) {
            System.out.println("deque is empty");
            return -1;
        }

        int removed = arr[rear];

        if (size == 1) {
            fronth = 0;
            rear = -1;
        } else {
            rear = (rear - 1 + capacity) % capacity;
        }

        size--;
        return removed;
    }

    int getfronth() {
        if (size == 0) {
            System.out.println("deque is empty");
            return -1;
        }

        return arr[fronth];
    }

    int getrear() {
        if (size == 0) {
            System.out.println("deque is empty");
            return -1;
        }

        return arr[rear];
    }

    boolean isEmpty() {
        return size == 0;
    }

    boolean isFull() {
        return size == capacity;
    }

    int getsize() {
        return size;
    }

    void display() {
        if (size == 0) {
            System.out.println("deque is empty");
            return;
        }

        int i = fronth;

        for (int j = 0; j < size; j++) {
            System.out.print(arr[i] + " ");
            i = (i + 1) % capacity;
        }

        System.out.println();
    }

    public static void main(String[] args) {
        deque d = new deque(5);

        d.insertionrear(10);
        d.insertionrear(20);
        d.insertionFronth(5);
        d.insertionFronth(1);

        System.out.print("deque: ");
        d.display();

        System.out.println("fronth element: " + d.getfronth());
        System.out.println("rear element: " + d.getrear());

        System.out.println("deleted from fronth: " + d.deletionfronth());
        System.out.println("deleted from rear: " + d.deletionrear());

        System.out.print("after deletion: ");
        d.display();

        System.out.println("size: " + d.getsize());
        System.out.println("is empty: " + d.isEmpty());
        System.out.println("is full: " + d.isFull());
    }
}