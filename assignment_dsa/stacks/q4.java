package assignment_dsa.stacks;

import java.util.*;

public class q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();

        for (int i = 0; i < n; i++) {

            if (i % 2 == 0) {
                s1.push(arr[i]);
            } else {
                s2.push(arr[i]);
            }
        }
        System.out.println("poped element from stack1 is :" + s1.pop());
        System.out.println("poped element from stack2 is :" + s2.pop());
    }

}
