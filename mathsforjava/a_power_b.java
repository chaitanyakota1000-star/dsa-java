package mathsforjava;

public class a_power_b {
    public static void main(String args[]) {
        int a = 3;
        int b = 6;
        int res = find(a, b);
        System.out.println(res);
    }

    static int find(int a, int b) {
        int ans = 1;
        int base = a;
        while (b > 0) {
            int last_digit = b & 1;
            if (last_digit == 1) {
                ans *= base;
            }

            base *= base;
            b = b >> 1;

        }
        return ans;
    }

}
