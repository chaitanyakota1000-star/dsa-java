package recursion.maze;

import java.util.*;

public class basic_path {
    public static void main(String[] args) {
        ArrayList<String> Ans = new ArrayList<>();
        Ans = count(3, 3, "");
        System.out.println(Ans);

    }

    static ArrayList<String> count(int r, int c, String route) {
        if (r == 1 && c == 1) {
            ArrayList<String> L = new ArrayList<>();
            L.add(route);
            return L;
        }
        ArrayList<String> L = new ArrayList<>();
        // move right
        if (c > 1) {
            L.addAll(count(r, c - 1, route + "R"));
        }
        // move down
        if (r > 1) {
            L.addAll(count(r - 1, c, route + "D"));
        }

        return L;
    }
}
