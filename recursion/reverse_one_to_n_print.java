package recursion;

public class reverse_one_to_n_print {
    public static void main(String[] args) {
        fun(5);
    }

    static void fun(int n) {
        if (n == 0) {
            return;
        }
        fun(n - 1);
        System.out.print(n + " ");
    }

}
