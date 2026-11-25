package recursion;

public class palindrome {
    public static void main(String[] args) {
        int n = 122321;
        int no_digits = (int) Math.log10(n) + 1;
        int res = reverse_num(n, no_digits);
        if (n == res) {
            System.out.println(res + " : is a palindrom");
        } else {
            System.out.println(res + " : not a palindrome");
        }

    }

    static int reverse_num(int n, int num) {

        if (n == 0) {
            return 0;
        }
        int last_digit = n % 10;
        return (int) (last_digit * Math.pow(10, num - 1)) + reverse_num(n / 10, num - 1);
    }

}
