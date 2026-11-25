package recursion;

public class sum_1_to_n {
    public static void main(String args[]) {
        int n = 100;
        int res = find_sum(n);
        System.out.println(res);
    }

    static int find_sum(int n) {
        if (n == 0) {
            return 0;
        }
        return n + find_sum(n - 1);
    }

}
