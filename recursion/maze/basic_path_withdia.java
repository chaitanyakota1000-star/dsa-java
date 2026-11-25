package recursion.maze;

import java.util.*;

public class basic_path_withdia {
    public static void main(String[] args) {
        ArrayList<String> ans = new ArrayList<String>();
        ans = count(3, 3, " ");
        System.out.println(ans);

    }

    static ArrayList<String> count(int r, int c, String route) {
        if (c == 1 && r == 1) {
            ArrayList<String> L = new ArrayList<String>();
            L.add(route);
            return L;
        }
        ArrayList<String> L = new ArrayList<String>();
        // down
        if (r > 1) {
            L.addAll(count(r - 1, c, route + "D"));
        }
        // diagonal
        if (r > 1 && c > 1) {
            L.addAll(count(r - 1, c - 1, route + "d"));
        }
        // right
        if (c > 1) {
            L.addAll(count(r, c - 1, route + "R"));
        }

        return L;
    }
}
