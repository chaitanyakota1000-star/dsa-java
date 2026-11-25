package recursion.maze;

public class psudoco {
    public static void main(String[] args) {
        int[][] board = {
                { 5, 3, 0, 0, 7, 0, 0, 0, 0 },
                { 6, 0, 0, 1, 9, 5, 0, 0, 0 },
                { 0, 9, 8, 0, 0, 0, 0, 6, 0 },

                { 8, 0, 0, 0, 6, 0, 0, 0, 3 },
                { 4, 0, 0, 8, 0, 3, 0, 0, 1 },
                { 7, 0, 0, 0, 2, 0, 0, 0, 6 },

                { 0, 6, 0, 0, 0, 0, 2, 8, 0 },
                { 0, 0, 0, 4, 1, 9, 0, 0, 5 },
                { 0, 0, 0, 0, 8, 0, 0, 7, 9 }
        };
        if (solve(board)) {
            display(board);
        } else {
            System.out.println("No solution");
        }

    }

    static boolean solve(int board[][]) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] == 0) {
                    for (int k = 1; k <= 9; k++) {
                        if (is_safe(board, i, j, k)) {
                            board[i][j] = k;

                            if (solve(board)) {
                                return true;
                            }

                            board[i][j] = 0;
                        }
                    }
                    return false;
                }

            }
        }
        return true;
    }

    // issafe
    static boolean is_safe(int board[][], int rows, int cols, int num) {
        // check rows while
        for (int i = 0; i < board.length; i++) {
            if (board[rows][i] == num) {
                return false;
            }
        }
        // check cols
        for (int i = 0; i < board.length; i++) {
            if (board[i][cols] == num) {
                return false;
            }
        }
        // check the 3*3 matrix
        int N = (int) Math.sqrt(board.length);
        int r = rows - rows % N;
        int c = cols - cols % N;
        for (int i = r; i < r + 3; i++) {
            for (int j = c; j < c + 3; j++) {
                if (board[i][j] == num) {
                    return false;
                }
            }
        }
        return true;
    }

    static void display(int[][] board) {

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }

    }
}
