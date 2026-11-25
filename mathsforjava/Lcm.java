package mathsforjava;

public class Lcm {
    public static void main(String[] args) {
        int a = 4;
        int b = 9;
        int h = hcf(a, b);
        int lcm = lcm(a, b, h);
        System.out.println(lcm);
    }

    static int hcf(int a, int b) {
        if (b == 0) {
            return a;
        }
        return hcf(b, a % b);
    }

    static int lcm(int a, int b, int h) {
        return (a / h) * b;
    }
}
