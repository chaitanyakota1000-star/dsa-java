public class stack_ll {
    class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }
    Node head=null;
    int size=0;
    void push(int val){
        
        Node newnode=new Node(val);
        newnode.next=head;
        head=newnode;
        size++;
    }
    int pop(){
        if(size==0){
            System.out.println("linked list is empty");
            return -1;
        }
        Node removed=head;
        head=head.next;
        size--;
        return removed.val;
    }
    int peek(){
        if(size==0){
            System.out.println("stack is empty");
            return -1;
        }
        return head.val;
    }
    boolean isEmpty(){
        return size==0;
    }
    int getsize(){
    return size;
}
    void display(){
        if(head==null){
            System.out.println("stack is empty");
            return ;
        }
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.val + " ");
            temp=temp.next;
        }
        System.out.println();
    }
     public static void main(String[] args) {
        stack_ll s = new stack_ll();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        System.out.print("stack: ");
        s.display();

        System.out.println("top element: " + s.peek());

        System.out.println("deleted: " + s.pop());
        System.out.println("deleted: " + s.pop());

        System.out.print("after deletion: ");
        s.display();

        System.out.println("size: " + s.getsize());
        System.out.println("is empty: " + s.isEmpty());
    }
}
