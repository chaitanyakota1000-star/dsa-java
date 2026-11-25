package stack_and_ques;

class customstack {

    protected int[] data;
    private static final int default_size = 10;
    int ptr = -1;

    public customstack() {
        this(default_size);
    }

    public customstack(int size) {
        this.data = new int[size];

    }

    public boolean push(int value) {
        if (isFull()) {
            System.out.println("stack is full");
            return false;
        }
        ptr++;
        data[ptr] = value;
        return true;
    }

    public int pop() throws Exception {
        if (isEmpty()) {
            throw new Exception("cannot pop from empty list");
        }
        int removed = data[ptr--];
        return removed;
    }

    private boolean isFull() {
        return ptr == data.length - 1;
    }

    private boolean isEmpty() {
        return ptr == -1;
    }

}
