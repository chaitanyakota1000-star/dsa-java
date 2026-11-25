package stack_and_ques;

class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
    }
}
class stack{
    Node head;
    //push
    public void push(int value){
        Node temp=new Node(value);
        temp.next=head;
        head=temp;
    }
    //pop
    public void pop(){
        if(head==null){
            System.out.println("empty");
            return;
        }
        System.out.println(head.data);
        head=head.next;
    }
    //peek
    public void peek(){
        System.out.println(head.data);
    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }

}

public class stack_ll {

    
}
