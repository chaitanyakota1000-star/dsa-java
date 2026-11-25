package assignment_dsa.stacks;

import java.util.*;

public class q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int prices[] = new int[n];
        int span[] = new int[n];

        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            while (!s.isEmpty() && prices[i] >= prices[s.peek()]) {
                s.pop();
            }

            if (s.isEmpty()) {
                span[i] = i + 1;
            } else {
                span[i] = i - s.peek();
            }
            s.push(i);

        }
        for (int i = 0; i < n; i++) {
            System.out.println(span[i] + " ");
        }
    }

}
