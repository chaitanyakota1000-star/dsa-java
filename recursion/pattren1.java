package recursion;

public class pattren1 {
    public static void main(String[] args) {
        int n = 5;
        find(n - 1, n - 1, 0);
    }

    static void find(int n, int r, int c) {
        if (n == 0) {
            return;
        }

        if (r > c) {
            System.out.print("*");
            find(n, r, c + 1);
        } else {
            System.out.println();
            find(n - 1, r - 1, 0);
        }
    }

}
