package recursion;

public class subsets {
    public static void main(String[] args) {
        String word = "abc";
        String p = "";
        substring(p, word);
    }

    static void substring(String p, String word) {
        if (word.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = word.charAt(0);
        substring(p + ch, word.substring(1));
        substring(p, word.substring(1));
    }

}
