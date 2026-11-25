package Linear_Search;

public class linear_search_string {
    public static void main(String[] args) {
        String name = "chaitanya";
        char target = 't';

        boolean result = search(name, target);
        System.out.println(result);
    }

    static boolean search(String name, char target) {
        for (int i = 0; i < name.length(); i++) {
            int element = name.charAt(i);
            if (element == target) {
                return true;
            }
        }
        return false;
    }

}
