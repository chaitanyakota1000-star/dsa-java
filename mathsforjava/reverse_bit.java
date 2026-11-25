package mathsforjava;

public class reverse_bit {
    public static void main(String args[]) {
        int n = 43261596;
        int res = find(n);
        System.out.println(res);
    }

    static int find(int n) {
        int ans = 0;
        for (int i = 0; i < 32; i++) {
            ans = ans << 1 | n & 1;// used to append into the number
            n = n >>> 1;
        }
        return ans;
    }

}
