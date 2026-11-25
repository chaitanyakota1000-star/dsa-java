public class circular_queue {
    protected int data[];
    private static final int default_size=10;
    int front=0;
    int end=0;
    int size=0;
    circular_queue(){
        this(default_size);
    }
    circular_queue(int size){
        this.data=new int[size];
    }

    void enqueue(int val){
        if(isFull()){
            System.out.println("queue is full");
            return ;
        }
        data[end]=val;
        end++;
        end=end%data.length;
        size++;
    }
    int dequeue(){
        if(isEmpty()){
            System.out.println("queue is full");
            return -1;
        }
        int removed=data[front];
        front++;
        front=front%data.length;
        size--;
        return removed;
    }
    boolean isFull(){
        return size==data.length;
    }
    boolean isEmpty(){
        return size==0;
    }
    int getsize() {
        return size;
    }
    int getrear(){
        if(size==0){
            System.out.println("queue is empty");
            return -1;
        }
        return data[(end - 1 + data.length) % data.length];
    }
    int getfront(){
        if(size==0){
            System.out.println("queue is empty");
            return -1;
        }
        return data[front];
    }
    int peek(){
        if(size==0){
            System.out.println("queue is empty");
            return -1;
        }
        return data[front];
    }
    void display() {
        if (size == 0) {
            System.out.println("queue is empty");
            return;
        }

        int i = front;

        for (int j = 0; j < size; j++) {
            System.out.print(data[i] + " ");
            i = (i + 1) % data.length;
        }

        System.out.println();
    }

    public static void main(String[] args) {
        circular_queue q = new circular_queue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        System.out.print("queue: ");
        q.display();

        System.out.println("front element: " + q.peek());
        System.out.println("rear element: " + q.getrear());

        System.out.println("deleted: " + q.dequeue());
        System.out.println("deleted: " + q.dequeue());

        q.enqueue(60);
        q.enqueue(70);

        System.out.print("after insertion: ");
        q.display();

        System.out.println("size: " + q.getsize());
        System.out.println("is empty: " + q.isEmpty());
        System.out.println("is full: " + q.isFull());
    }

}
