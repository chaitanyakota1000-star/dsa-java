package assignment_dsa.queue;
import java.util.*;
public class q3 {
    
    static int[] q;
    static int front=-1;
    static int rear=-1;

     static void enqueue(int data){
        if(rear==q.length-1){
            return;
        }
        if(front==-1){
            front=0;
        }
        rear++;
        q[rear]=data;
    }
    static void dequeu(){
        if(front==-1 || front>rear){
            return ;
        }
        front++;
    }
    static void display(){
        for(int i=front;i<=rear;i++){
            System.out.print(q[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        q=new int[n];
        for(int i=0;i<n;i++){
            int data=sc.nextInt();
            enqueue(data);
        }
        while(front<=rear){
            dequeu();
            if(front<=rear)
            display();
        }
    }
    
}
