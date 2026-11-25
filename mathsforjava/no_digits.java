package mathsforjava;

public class no_digits {
    public static void main(String args[]) {
        int base = 2;
        int n = 10;
        double res = Math.log(n) / Math.log(base) + 1;
        int result = (int) res;
        System.out.println(result);
        /*
         * int num = find_number(n);
         * System.out.println(num);
         * }
         * 
         * static int find_number(int n) {
         * int count = 0;
         * while (n > 0) {
         * n = n >> 1;
         * count++;
         * }
         * return count;
         * }
         */
    }
}