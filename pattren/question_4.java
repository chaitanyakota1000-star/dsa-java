package pattren;

public class question_4 {
    public static void main(String[] args) {
        int n = 5;
        find(n);

    }

    static void find(int n) {
        for (int row = 0; row < n; row++) {
            for (int col = 0; col <= row; col++) {
                System.out.print((col + 1) + " ");
            }
            System.out.println();
        }
    }

}
