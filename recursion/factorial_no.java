package recursion;

public class factorial_no {
    public static void main(String[] args) {
        int res = factorial(5);
        System.out.println(res);
    }

    static int factorial(int n) {
        int res = n;
        if (n == 0) {
            return 1;
        }
        return res * factorial(n - 1);
    }

}
