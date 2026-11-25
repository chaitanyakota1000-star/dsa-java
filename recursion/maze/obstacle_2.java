package recursion.maze;

import java.util.*;

public class obstacle_2 {
    public static void main(String[] args) {
        ArrayList<String> L = new ArrayList<>();

        boolean[][] maze = {
                { true, true, true },
                { true, false, true },
                { true, true, true }
        };
        L = count(0, 0, maze, "");
        System.out.println(L);
    }

    static ArrayList<String> count(int r, int c, boolean maze[][], String route) {

        if (!maze[r][c]) {
            return new ArrayList<>();
        }
        if (r == maze.length - 1 && c == maze[0].length - 1) {
            ArrayList<String> L = new ArrayList<>();
            L.add(route);
            return L;
        }
        ArrayList<String> L = new ArrayList<>();
        if (r < maze.length - 1) {
            L.addAll(count(r + 1, c, maze, route + "R"));
        }
        if (c < maze[0].length - 1) {
            L.addAll(count(r, c + 1, maze, route + "D"));
        }
        return L;
    }
}
