package pattren;

public class question8 {

    public static void main(String[] args) {
        int n = 5;
        find(n);
    }

    static void find(int n) {
        for (int i = 0; i < n; i++) {
            int no_spaces = n - i - 1;
            for (int j = 0; j <= no_spaces; j++) {
                System.out.print(" ");
            }
            int no_stars = 2 * i + 1;
            for (int k = 0; k < no_stars; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
