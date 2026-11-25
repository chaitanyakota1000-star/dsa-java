package assignment_dsa.queue;

import java.util.*;

public class q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans[] = new int[n];

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();

            pq.offer(x);
            // if size is greater than 3 then remove the least elemnt because we dont
            // require it

            if (pq.size() > 3) {
                pq.poll();
            }
            // if less than 3 there is no multiplication is possible
            if (pq.size() < 3) {
                ans[i] = -1;
            } else {
                int a = pq.poll();
                int b = pq.poll();
                int c = pq.poll();
                ans[i] = a * b * c;
                pq.offer(a);
                pq.offer(b);
                pq.offer(c);
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.println(ans[i] + " ");
        }
    }
}
