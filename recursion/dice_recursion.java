package recursion;

import java.util.*;

public class dice_recursion {
    public static void main(String[] args) {
        int n = 4;
        ArrayList<String> ans = find("", n);
        System.out.println(ans);

    }

    static ArrayList<String> find(String p, int n) {
        ArrayList<String> ans = new ArrayList<>();
        if (n == 0) {
            ans.add(p);
            return ans;
        }

        for (int i = 1; i <= 6 && i <= n; i++) {

            ans.addAll(find(p + (i), n - i));
        }

        return ans;
    }

}
