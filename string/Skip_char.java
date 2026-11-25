package string;

import java.util.*;

public class Skip_char {
    public static void main(String[] args) {
        String word = "baccad";
        String ans = "";
        System.out.println(function(word, ans));
    }

    static String function(String word, String ans) {
        if (word.length() == 0) {
            return ans;
        }

        if (word.charAt(0) != 'a') {
            ans += word.charAt(0);

        }

        return function(word.substring(1), ans);

    }
}
