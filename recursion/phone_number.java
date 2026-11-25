package recursion;

import java.util.*;

public class phone_number {
    public static void main(String[] args) {
        String ques = "23";
        ArrayList<String> ans = find("", ques);
        System.out.println(ans);
    }

    static ArrayList<String> find(String e, String ques) {
        ArrayList<String> ans = new ArrayList<>();
        if (ques.isEmpty()) {
            ans.add(e);
            return ans;
        }
        int start = ((ques.charAt(0) - '0') - 2) * 3;
        int end = ((ques.charAt(0) - '0') - 1) * 3;
        for (int i = start; i < end; i++) {
            ans.addAll(find(e + (char) ('a' + i), ques.substring(1)));
        }
        return ans;
    }

}
