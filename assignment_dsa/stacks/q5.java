package assignment_dsa.stacks;

import java.util.*;

public class q5 {
    public static boolean isbalanced(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            }
            if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char x = stack.pop();
                if (ch == ')' && x != '(') {
                    return false;
                }
                if (ch == ']' && x != '[') {
                    return false;
                }
                if (ch == '}' && x != '{') {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        if (isbalanced(s)) {
            System.out.println("is balanced");
        } else {
            System.out.println("is not balanced");
        }

    }

}
