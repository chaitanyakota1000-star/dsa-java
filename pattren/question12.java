package pattren;

public class question12 {
    public static void main(String[] args) {
        int n = 5;
        find(n);
    }

    static void find(int n) {
        for (int i = 0; i < n; i++) {
            int spaces = i;
            for (int k = 0; k < spaces; k++) {
                System.out.print(" ");
            }
            int stars = n - i;
            for (int j = 0; j < stars; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i = 2; i <= n; i++) {
            int spaces_down = n - i;
            for (int k = 0; k < spaces_down; k++) {
                System.out.print(" ");
            }
            int star_down = i;
            for (int j = 0; j < star_down; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
