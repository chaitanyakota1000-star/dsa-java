package pattren;

public class question11 {
    public static void main(String[] args) {
        int n = 5;
        find(n);
    }

    static void find(int n) {
        for (int i = 0; i < n; i++) {
            int spaces = i;
            for (int j = 0; j < spaces; j++) {
                System.out.print(" ");
            }
            int stars = n - i;
            for (int k = 0; k < stars; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
