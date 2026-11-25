package recursion;

public class steps_to_reduce_zero {
    public static void main(String[] args) {
        int n = 14;
        int count = 0;
        int res = find(n, count);
        System.out.println(res);
    }

    static int find(int n, int count) {
        if (n == 0) {
            return count;
        }
        if (n % 2 == 0) {

            return find(n / 2, count + 1);
        } else {

            return find((n - 1), count + 1);
        }
    }

}
