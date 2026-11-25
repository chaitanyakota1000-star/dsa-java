package assignment_dsa.stacks;

import java.util.*;

public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] A = new int[n];

        for (int i = 0; i < n; i++) {
            A[i] = sc.nextInt();
        }

        int F[] = new int[n];
        int G[] = new int[n];

        Arrays.fill(F, -1);
        Arrays.fill(G, -1);

        Stack<Integer> s = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!s.isEmpty() && A[s.peek()] <= A[i]) {
                s.pop();
            }
            if (!s.isEmpty()) {
                F[i] = s.peek();
            }
            s.push(i);
        }

        Stack<Integer> g = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!g.isEmpty() && A[g.peek()] <= A[i]) {
                g.pop();
            }
            if (!g.isEmpty()) {
                F[i] = g.peek();
            }
            g.push(i);
        }

        for (int i = 0; i < n; i++) {
            if (F[i] == -1) {
                System.out.println("1 ");
            } else if (G[i] == -1) {
                System.out.println("1 ");
            } else {
                System.out.println(A[G[F[i]]] + " ");
            }
        }

    }
}
