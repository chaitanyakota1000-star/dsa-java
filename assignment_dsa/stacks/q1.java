package assignment_dsa.stacks;

import java.util.*;

public class q1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            s2.push(arr[i]);
        }
        for (int i = n - 1; i >= 0; i--) {
            s1.push(arr[i]);
        }
        ArrayList<Integer> ans = new ArrayList<>();

        while (!s1.isEmpty() && !s2.isEmpty()) {
            int a = s1.peek();
            int b = s2.peek();
            if (a > b) {
                ans.add(1);
                s2.pop();
            } else if (a < b) {
                ans.add(2);
                s1.pop();
            } else {
                ans.add(0);
                s1.pop();
                s2.pop();
            }
        }
        System.out.println(ans);

    }
}
