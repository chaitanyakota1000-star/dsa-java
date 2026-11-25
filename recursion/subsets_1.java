package recursion;

import java.util.*;

//making subset using recursion
public class subsets_1 {
    public static void main(String[] args) {
        String word = "abc";
        ArrayList<String> ans = subset("", word);
        System.out.println(ans);
    }

    static ArrayList<String> subset(String p, String word) {
        ArrayList<String> A = new ArrayList<>();

        if (word.isEmpty()) {
            A.add(p);
            return A;
        }
        char ch = word.charAt(0);
        ArrayList<String> L = subset(p + ch, word.substring(1));
        ArrayList<String> R = subset(p, word.substring(1));
        L.addAll(R);

        return L;
    }

}
