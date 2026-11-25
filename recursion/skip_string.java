package recursion;

public class skip_string {
    public static void main(String[] args) {
        String word = "bscdjyeapplesgfsg";
        skip("", word);
    }

    static void skip(String p, String word) {
        if (word.isEmpty()) {
            System.out.println(p);
            return;
        }

        if (word.startsWith("apple")) {
            skip(p, word.substring(5));
        } else {
            skip(p + word.charAt(0), word.substring(1));
        }
    }
}
