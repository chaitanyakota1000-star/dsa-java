package mathsforjava;

public class xor_from_a_to_b {
    public static void main(String args[]) {
        int a = 3;
        int b = 10;
        int res = xor(b) ^ xor(a - 1);
        System.out.println(res);
    }

    static int xor(int b) {

        if (b % 4 == 0) {
            return b;
        } else if (b % 4 == 1) {
            return 1;
        } else if (b % 4 == 2) {
            return b + 1;
        } else {
            return 0;
        }

    }
}
