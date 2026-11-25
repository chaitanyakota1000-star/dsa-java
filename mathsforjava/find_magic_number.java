package mathsforjava;
//magic number for nth number 

public class find_magic_number {
    public static void main(String[] args) {
        int n = 6;
        int res = find(n);
        System.out.println(res);
    }

    static int find(int n) {
        int count = 1;
        int ans = 0;
        while (n > 0) {
            int m = n & 1;
            ans += m * Math.pow(5, count);
            count++;
            n = n >> 1;

        }
        return ans;
    }

}
