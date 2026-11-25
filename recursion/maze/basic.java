package recursion.maze;

//to count the possible path
public class basic {
    public static void main(String[] args) {
        int row = 3;
        int col = 3;
        int co = 0;
        int res = count(row, col);
        System.out.println(res);

    }

    static int count(int r, int c) {
        if (r == 1 || c == 1) {
            return 1;
        }

        int left = count(r - 1, c);
        int right = count(r, c - 1);

        return left + right;
    }
}
