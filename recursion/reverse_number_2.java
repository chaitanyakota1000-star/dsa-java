package recursion;

public class reverse_number_2 {
    public static void main(String[] args) {
        int n = 1574;
        int no_digits = (int) Math.log10(n) + 1;
        int res = reverse_num(n, no_digits);
        System.out.println(res);
    }

    static int reverse_num(int n, int num) {

        if (n == 0) {
            return 0;
        }
        int last_digit = n % 10;
        return (int) (last_digit * Math.pow(10, num - 1)) + reverse_num(n / 10, num - 1);
    }

}
