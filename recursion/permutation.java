package recursion;

import java.util.*;

public class permutation {
    public static void main(String[] args) {
        String s = "abc";
        // ArrayList<String> ans = permutation_list("", s);
        int ans = count_no_of_steps("", s);
        System.out.println(ans);
    }

    static void find(String processed, String unprocessed) {

        int end = processed.length();
        if (unprocessed.isEmpty()) {
            System.out.println(processed);
            return;
        }
        char ch = unprocessed.charAt(0);
        for (int i = 0; i <= processed.length(); i++) {
            String left = processed.substring(0, i);
            String right = processed.substring(i, end);

            find(left + ch + right, unprocessed.substring(1));
        }
    }

    static ArrayList<String> permutation_list(String processed, String unprocessed) {
        ArrayList<String> ans = new ArrayList<>();
        if (unprocessed.isEmpty()) {
            ans.add(processed);
            return ans;
        }
        char ch = unprocessed.charAt(0);
        for (int i = 0; i <= processed.length(); i++) {
            String left = processed.substring(0, i);
            String right = processed.substring(i, processed.length());
            ans.addAll(permutation_list(left + ch + right, unprocessed.substring(1)));

        }
        return ans;
    }

    static int count_no_of_steps(String processed, String unprocessed) {
        int count = 0;
        if (unprocessed.isEmpty()) {
            return 1;
        }
        char ch = unprocessed.charAt(0);
        for (int i = 0; i <= processed.length(); i++) {
            String left = processed.substring(0, i);
            String right = processed.substring(i, processed.length());
            count += count_no_of_steps(left + ch + right, unprocessed.substring(1));
        }
        return count;
    }

}
