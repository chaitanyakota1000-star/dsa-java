package pattren;

public class question3 {
    public static void main(String[] args) {
        int n = 5;
        res(n);
    }

    static void res(int n) {
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n - row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
