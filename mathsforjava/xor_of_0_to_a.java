package mathsforjava;

public class xor_of_0_to_a {
    public static void main(String args[]) {
        int a = 10;
        int res = find(a);
        System.out.println(res);
    }

    static int find(int a) {
        int sum = 0;
        if (a % 4 == 0) {
            sum += a;
        } else if (a % 4 == 1) {
            sum += 1;
        } else if (a % 4 == 2) {
            sum += a + 1;
        } else {
            sum += 0;
        }
        return sum;
    }

}
