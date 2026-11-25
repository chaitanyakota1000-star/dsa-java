package mathsforjava;

public class sqrt {
    public static void main(String[] args) {
        int n = 40;
        int p = 3;
        double res = sqrt_check(n, p);
        System.out.println(res);
    }

    static double sqrt_check(int n, int p) {
        int start = 0;
        int end = n;
        double root = 0.0;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mid * mid == n) {
                return mid;
            }
            if (mid * mid > n) {
                end = mid - 1;
            }
            if (mid * mid < n) {
                start = mid + 1;
            }
        }
        root = end;
        double increament = 0.1;
        for (int i = 0; i < p; i++) {
            while (root * root <= n) {
                root += increament;
            }
            root -= increament;
            increament /= 10;
        }
        return root;
    }
}
