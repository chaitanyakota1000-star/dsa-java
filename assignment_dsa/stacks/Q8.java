package assignment_dsa.stacks;

import java.util.*;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int height[] = new int[n];

        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();
        }

        int next[] = new int[n];
        Arrays.fill(next, -1);

        Stack<Integer> s = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!s.isEmpty() && height[s.peek()] <= height[i]) {
                s.pop();
            }
            if (!s.isEmpty()) {
                next[i] = s.peek();
            }
            s.push(i);
        }
        int xor[] = new int[n];
        int max = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (next[i] == -1) {
                xor[i] = height[i];
            } else {
                xor[i] = height[i] ^ xor[next[i]];
            }
            max = Math.max(max, xor[i]);
        }
        System.out.println(max);
    }
}
