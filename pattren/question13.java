package pattren;

public class question13 {
    public static void main(String[] args) {
        int n = 5;
        find(n);
    }

    static void find(int n) {
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                int j = 0;
                while (j < n - 1) {
                    System.out.print(" ");
                    j++;
                }
                System.out.print("* ");
                System.out.println();
            } else if (i > 0 && i < n - 1) {
                int spaces = n - i - 1;
                for (int j = 0; j < spaces; j++) {
                    System.out.print(" ");
                }
                System.out.print("*");
                int inner_spaces = 2 * i - 1;
                for (int k = 0; k < inner_spaces; k++) {
                    System.out.print(" ");
                }
                System.out.print("*");
                System.out.println();

            } else {
                for (int k = 0; k < 2 * n - 1; k++) {
                    System.out.print("*");
                }

            }

        }
    }
}
