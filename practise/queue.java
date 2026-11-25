public class queue {
    class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }
    Node head=null;
    Node tail=null;
    int size=0;
    void push(int val){
        if(head==null){
            Node newnode=new Node(val);
            head=newnode;
            tail=newnode;
        }
        Node newnode=new Node(val);
        tail.next=newnode;
        tail=newnode;
        size++;
    }
    int pop(){
        if(size==0){
            System.out.println("queue is empty");
            return -1;
        }
        if(size==1){
            head=null;
            tail=null;
        }
        int removed=head.val;
        size--;
        head=head.next;
        return removed;

    }
    int peek(){
        if(size==0){
            System.out.println("queue is empty");
            return -1;
        }
        return head.val;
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
    return tail.val;
    }
     void display() {
        if (head == null) {
            System.out.println("queue is empty");
            return;
        }

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {
        queue q = new queue();

        q.push(10);
        q.push(20);
        q.push(30);
        q.push(40);

        System.out.print("queue: ");
        q.display();

        System.out.println("front element: " + q.peek());
        System.out.println("rear element: " + q.getrear());

        System.out.println("deleted: " + q.pop());
        System.out.println("deleted: " + q.pop());

        System.out.print("after deletion: ");
        q.display();

        System.out.println("size: " + q.getsize());
        System.out.println("is empty: " + q.isEmpty());
    }
    
}
