package string;

public class skip_char_2 {
    public static void main(String[] args) {
        String word = "bcaccacb";
        String ans = function(word);
        System.out.println(ans);
    }

    static String function(String word) {
        if (word.isEmpty()) {

            return "";
        }

        char ch = word.charAt(0);

        if (ch == 'a') {
            return function(word.substring(1));
        } else {
            return ch + function(word.substring(1));
        }

    }
}
