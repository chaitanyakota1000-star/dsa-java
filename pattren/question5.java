package pattren;

public class question5 {
    public static void main(String[] args) {
        int n = 8;
        find(n);

    }

    static void find(int n) {
        for (int row = 0; row < n + 1; row++) {
            if (row <= (n / 2)) {
                for (int col = 0; col <= row; col++) {
                    System.out.print("* ");
                }
                System.out.println();
            } else {
                for (int col = 0; col <= n - row; col++) {
                    System.out.print("* ");
                }
                System.out.println();
            }
        }
    }

}
