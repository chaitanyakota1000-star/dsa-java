package mathsforjava;

public class sqrt_1 {
    public static void main(String args[]) {
        int n = 40;
        double res = sqrt_find(n);
        System.out.println(res);
    }

    static double sqrt_find(int n) {
        double x = n;
        double root;
        while (true) {
            root = 0.5 * (x + (n / x));

            if (Math.abs(root - x) < 1) {
                break;
            }
            x = root;

        }
        return root;
    }

}
