package mathsforjava;

public class HCF {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int res = hcf(a, b);
        System.out.println(res);
    }

    static int hcf(int a, int b) {
        /*
         * if (a == 0) {
         * return b;
         * }
         * return hcf(a % b, a);
         * }
         */
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;

        }
        return a;
    }
}