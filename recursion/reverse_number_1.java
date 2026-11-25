package recursion;

public class reverse_number_1 {
    public static void main(String[] args) {
        int n = 1824;
        int res = reverse_number(n);
        System.out.println(res);
    }

    static int sum = 0;

    static int reverse_number(int n) {

        if (n == 0) {
            return sum;
        }

        sum = sum * 10 + n % 10;
        return reverse_number(n / 10);
    }

}
