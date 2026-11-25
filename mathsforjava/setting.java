package mathsforjava;

public class setting {
    // setting the ith as 1
    public static void main(String[] args) {
        int num = 41;
        int bit = 3;

        System.out.println(set(num, bit));
    }

    static int set(int num, int bit) {
        int mash = 1 << (bit - 1);
        return num | mash;

    }

}
