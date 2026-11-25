package assignment_dsa.stacks;

import java.util.*;

public class q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String exp = sc.nextLine();

        Stack<String> s = new Stack<>();
        for (int i = exp.length() - 1; i >= 0; i--) {
            char ch = exp.charAt(i);

            // if operand
            if (Character.isLetterOrDigit(ch)) {
                s.push(String.valueOf(ch));
            }
            // operator
            else {
                if (s.size() < 2) {
                    System.out.println("invalid expression");
                    return;
                }
                String operand1 = s.pop();
                String operand2 = s.pop();

                String result = operand1 + operand2 + ch;

                s.push(result);
            }
        }
        System.out.println(s.peek());
    }

}
