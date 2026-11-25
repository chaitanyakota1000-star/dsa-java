package stack_and_ques;

import java.util.*;

public class basic {
    public static void main(String[] args) {
        // Stack<Integer> s = new Stack<>();

        // s.push(30);
        // s.push(7);
        // s.push(6);

        // System.out.println(s.pop());
        // System.out.println(s.pop());
        // System.out.println(s.pop());

        Queue<Integer> Q = new LinkedList<>();
        Q.add(3);
        Q.add(6);
        Q.add(5);
        Q.add(19);
        Q.add(1);
        System.out.println(Q.peek());
        System.out.println(Q.remove());
        System.out.println(Q.remove());
    }

}
