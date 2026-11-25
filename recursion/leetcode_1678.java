package recursion;

public class leetcode_1678 {
    public static void main(String[] args) {
        String word = "G()(al)";
        skip("", word);
    }

    static void skip(String p, String word) {
        if (word.isEmpty()) {
            System.out.println(p);
            return;
        }
        if (word.charAt(0) == 'G') {

            skip(p + 'G', word.substring(1));
        }
        if (word.startsWith("()")) {
            skip(p + 'o', word.substring(2));
        }
        if (word.startsWith("(al)")) {
            skip(p + "al", word.substring(4));
        }
    }
}
