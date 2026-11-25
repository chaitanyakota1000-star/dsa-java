package mathsforjava;

public class is_prime {
    public static void main(String[] args) {
        int n = 13;
        boolean res = check_prime(n);
        System.out.println(res);
    }

    static boolean check_prime(int n) {
        if (n < 2) {
            return false;
        }
        int c = 2;
        while (c * c <= n) {
            if (n % c == 0) {
                return false;
            }

            c++;
        }
        return true;
    }

    /*
     * static boolean check_prime(int n) {
     * if (n < 2) {
     * return false;
     * }
     * if (n == 2) {
     * return true;
     * }
     * if (n % 2 == 0) {
     * return false;
     * }
     * for (int i = 2; i < Math.sqrt(n); i++) {
     * if (n % i == 0) {
     * return false;
     * }
     * }
     * return true;
     * }
     */
}
