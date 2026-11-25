package recursion.maze;

import java.util.*;

public class obstacle {
    public static void main(String[] args) {
        ArrayList<String> L = new ArrayList<>();
        L = count(0, 0, "");
        System.out.println(L);
    }

    static ArrayList<String> count(int r, int c, String route) {
        if (r == 1 && c == 1) {
            return new ArrayList<>();
        }
        if (r == 2 && c == 2) {
            ArrayList<String> L = new ArrayList<>();
            L.add(route);
            return L;
        }
        ArrayList<String> L = new ArrayList<>();
        if (r < 2) {
            L.addAll(count(r + 1, c, route + "R"));
        }
        if (c < 2) {
            L.addAll(count(r, c + 1, route + "L"));
        }
        return L;
    }
}
