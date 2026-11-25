package pattren;

public class question10 {
    public static void main(String[] args) {
        int n = 5;
        find(n);
    }

    static void find(int n) {
        for (int i = 0; i < n; i++) {
            int spaces = n - i;
            for (int j = 0; j < spaces; j++) {
                System.out.print(" ");
            }
            int star = i + 1;
            for (int j = 0; j < star; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
