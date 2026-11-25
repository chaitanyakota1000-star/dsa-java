package stack_and_ques;

class customQueue {
    protected int[] data;
    private static final int default_size = 10;
    int end = 0;

    public customQueue() {
        this(default_size);
    }

    public customQueue(int size) {
        this.data = new int[size];
    }

    public boolean insert(int value) {
        if (isFull()) {
            System.out.println("stack is full");
            return false;
        }
        data[end] = value;
        end++;

        return true;
    }

    public int pop() throws Exception {
        if (isEmpty()) {
            throw new Exception("cannot pop from empty list");
        }
        int removed = data[0];
        for (int i = 1; i < end; i++) {
            data[i - 1] = data[i];
        }
        end--;
        return removed;
    }

    private boolean isFull() {
        return end == data.length;
    }

    private boolean isEmpty() {
        return end == 0;
    }

    public void display() {
        for (int i = 0; i < end; i++) {
            System.out.print(data[i] + " ");
        }
    }
}

class custom_queue {
    public static void main(String[] args) {
        customQueue c = new customQueue();
        c.insert(10);
        c.insert(20);
        c.insert(30);
        c.display();

        try {
            c.pop();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
        c.display();
    }
}