package recursion.maze;

public class queens_ {
    public static void main(String[] args) {
        int N = 4;
        int count = 0;
        boolean board[][] = new boolean[N][N];

        count(board, 0, count);
    }

    static void count(boolean board[][], int rows, int count) {

        if (rows == board.length) {
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board.length; j++) {
                    if (board[i][j]) {
                        System.out.print("Q " + " ");
                    } else {
                        System.out.print("* ");
                    }
                }
                System.out.println();
            }
            System.out.println();
            return;
        }
        // check each col
        for (int col = 0; col < board[0].length; col++) {

            if (is_safe(rows, col, board)) {
                // it is safe place queen
                board[rows][col] = true;

                count(board, rows + 1, count + 1);
            }
            // back taraking it makes chages to true for next
            board[rows][col] = false;
        }
    }

    static boolean is_safe(int rows, int cols, boolean board[][]) {
        // check for top straight
        for (int i = rows - 1; i >= 0; i--) {
            if (board[i][cols]) {
                return false;
            }
        }
        // check for upper diagonal left
        int r = rows - 1;
        int c = cols - 1;
        while (r >= 0 && c >= 0) {
            if (board[r][c]) {
                return false;
            }
            r--;
            c--;
        }
        // check for uppper right diagonal
        int r_ = rows - 1;
        int c_ = cols + 1;
        while (r_ >= 0 && c_ < board.length) {
            if (board[r_][c_]) {
                return false;
            }
            r_--;
            c_++;
        }
        return true;
    }
}
