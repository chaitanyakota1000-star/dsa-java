package recursion.maze;

public class matrix_path {
    public static void main(String[] args) {
        int rows = 3;
        int cols = 3;
        int path[][] = new int[rows][cols];
        int count = 0;
        boolean[][] maze = {
                { true, true, true },
                { true, true, true },
                { true, true, true }
        };
        count(0, 0, path, count, maze);
    }

    static void count(int rows, int cols, int path[][], int count, boolean maze[][]) {
        if (!maze[rows][cols]) {
            return;
        }
        if (maze[0].length - 1 == cols && maze.length - 1 == rows) {
            path[rows][cols] = count;
            for (int i = 0; i <= maze.length - 1; i++) {
                for (int j = 0; j <= maze[0].length - 1; j++) {
                    System.out.print(path[i][j] + " ");
                }

                System.out.println();
            }
            System.out.println();
            path[rows][cols] = 0;
            return;
        }

        maze[rows][cols] = false;
        path[rows][cols] = count;
        // down
        if (rows < maze.length - 1) {
            count(rows + 1, cols, path, count + 1, maze);
        }
        // right
        if (cols < maze[0].length - 1) {
            count(rows, cols + 1, path, count + 1, maze);
        }
        // up
        if (rows > 0) {
            count(rows - 1, cols, path, count + 1, maze);
        }
        // left
        if (cols > 0) {
            count(rows, cols - 1, path, count + 1, maze);
        }

        maze[rows][cols] = true;
        path[rows][cols] = 0;
    }

}
