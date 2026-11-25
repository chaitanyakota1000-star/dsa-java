package recursion;

public class sum_of_digits {
    public static void main(String[] args) {
        int n = 1342;
        int res = sum_digits(n);
        System.out.println(res);
    }

    static int sum_digits(int n) {
        if (n == 0) {
            return 0;
        }
        return n % 10 + sum_digits(n / 10);
    }
}
