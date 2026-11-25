package pattren;

public class question14 {
    public static void main(String[] args) {
        int n = 5;
        find(n);
    }

    static void find(int n) {
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                for (int k = 0; k < 2 * n - 1; k++)
                    System.out.print("*");
            } else if (i > 0 && i < n) {

                int outspaces = i;
                for (int k = 0; i < outspaces; k++) {
                    System.out.print(" ");
                }
                System.out.print("*");
                int innerspace = 2 * (n - i) - 3;
                for (int j = 0; j < innerspace; j++) {
                    if (innerspace < 0) {
                        System.out.print("*");
                        break;
                    }
                    System.out.print(" ");
                }
                System.out.print("*");
                System.out.println();
            }

        }

    }
}
