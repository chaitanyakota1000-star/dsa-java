package recursion;

public class palindrome_1 {
    public static void main(String[] args) {
        int n = 121;
        int no_digits = (int) Math.log10(n) + 1;
        int start = 0;
        int end = no_digits;
        int arr[] = new int[no_digits];
        for (int i = 0; i < no_digits; i++) {
            arr[i] = n % 10;
            n = n / 10;
        }

        boolean res = palindrom(arr, start, end - 1, no_digits);
        System.out.println(res);
    }

    static boolean palindrom(int arr[], int s, int e, int len) {

        if (s >= e) {
            return true;
        }
        if (arr[s] != arr[e]) {
            return true;
        }

        return palindrom(arr, s + 1, e - 1, len);

    }
}
