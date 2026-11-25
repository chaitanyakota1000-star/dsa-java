package mathsforjava;

public class number_of_set_bits {
    public static void main(String args[]) {
        int n = 9;
        int res = find(n);
        System.out.println(res);
    }

    static int find(int n) {

        if (n == 0) {
            return 0;
        }

        return 1 + find(n & n - 1);

    }
}
