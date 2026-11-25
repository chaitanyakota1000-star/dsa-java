package mathsforjava;

public class power_of_2 {
    public static void main(String args[]) {
        int n = 16;
        // boolean res = is_true(n);
        boolean res = is_true(n);
        System.out.println(res);
    }

    /*
     * static boolean is_true(int n) {
     * int count = 0;
     * while (n > 0) {
     * int last_digit = n & 1;
     * if (last_digit == 1) {
     * count++;
     * }
     * 
     * n = n >> 1;
     * }
     * 
     * if (count == 1) {
     * return true;
     * }
     * return false;
     * }
     */
    static boolean is_true(int n) {
        int r = n & n - 1;
        return r == 0;
    }
}
