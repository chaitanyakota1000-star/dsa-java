package recursion;

public class no_zero {
    public static void main(String[] args) {
        int n = 30204;
        int count = 0;
        int ans = find_zero(n, count);
        System.out.println(ans);
    }

    static int find_zero(int n, int c) {
        if (n == 0) {
            return c;
        }
        int rem = n % 10;
        if (rem == 0) {
            c++;
        }
        return find_zero(n / 10, c);

    }

}
