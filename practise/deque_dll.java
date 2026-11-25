public class deque_dll {
    class Node{
        int val;
        Node next;
        Node prev;
        Node(int val){
            this.val=val;
        }
    }
    Node head=null;
    Node tail=null;
    int size=0;
    void insertion_fronth(int val){
        if(head==null){
            Node newnode=new Node(val);
            head=newnode;
            tail=newnode;
        }
        else{
        Node newnode=new Node(val);
        newnode.next=head;
        head.prev=newnode;
        head=newnode;
        }
        size++;

    }
    void insertion_rear(int val){
        if(head==null){
            Node newnode=new Node(val);
            head=newnode;
            tail=newnode;
        }
         else{
        Node newnode=new Node(val);
            tail.next=newnode;
            newnode.prev=tail;
            tail=newnode;
         }
         size++;
    }
    int deletion_fronth(){
        if(head==null){
            System.out.println("deque is empty");
            return -1;
        }
        int removed=head.val;
        if(size==1){
            head=null;
            tail=null;
        }
        else{
            head=head.next;
            head.prev=null;
        }
        size--;
        return removed;
    }
    int deletion_rear(){
        if(tail==null){
            System.out.println("deque is empty");
            return -1;
        }
        int removed=tail.val;
        if(size==1){
            head=null;
            tail=null;
        }
        else{
            tail=tail.prev;
            tail.next=null;
        }
        size--;
        return removed;
    }
    int getfronth(){
        if(head==null){
            System.out.println("dequee is empty");
            return -1;
        }
        return head.val;
    }
    int getrear(){
        if(tail==null){
            System.out.println("dequee is empty");
            return -1;
        }
        return tail.val;
    }
    boolean isEmpty(){
        return size==0;
    }
    int getsize(){
        return size;
    }
     void display() {
        if (head == null) {
            System.out.println("deque is empty");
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
        deque_dll d = new deque_dll();

        d.insertion_rear(10);
        d.insertion_rear(20);
        d.insertion_fronth(5);
        d.insertion_fronth(1);

        System.out.print("deque: ");
        d.display();

        System.out.println("front element: " + d.getfronth());
        System.out.println("rear element: " + d.getrear());

        System.out.println("deleted from front: " + d.deletion_fronth());
        System.out.println("deleted from rear: " + d.deletion_rear());

        System.out.print("after deletion: ");
        d.display();

        System.out.println("size: " + d.getsize());
        System.out.println("is empty: " + d.isEmpty());
    }


}
