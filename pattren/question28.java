package pattren;

public class question28 {
    public static void main(String[] args) {
        int n = 5;
        find(n);

    }

    static void find(int n) {
        for (int row = 1; row <= 2 * n - 1; row++) {
            int current = row <= n ? row : 2 * n - row;
            for (int col = 1; col < n - current + 1; col++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= current; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }

}
