package assignment_dsa.queue;

import java.util.*;

public class q10 {
    static int queue[];
    static int front = -1;
    static int rear = -1;

    static void enqueue(int data) {
        rear++;
        queue[rear] = data;

        if (front == -1) {
            front = 0;
        }
    }

    static void reverse() {
        for (int i = front, j = rear; i < j; i++, j--) {
            int temp = queue[i];
            queue[i] = queue[j];
            queue[j] = temp;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        queue = new int[n];

        // Enqueue all elements
        for (int i = 0; i < n; i++) {
            int data = sc.nextInt();
            enqueue(data);
        }

        // Reverse
        reverse();

        // Print reversed queue
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
    }

}
