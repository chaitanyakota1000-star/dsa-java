package pattren;

public class question7 {
    public static void main(String[] args) {
        int n = 5;
        find(n);
    }

    static void find(int n) {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(" ");
            }

            for (int k = n; k > i; k--) {
                System.out.print("*");
            }
            System.out.println();

        }
    }
}
