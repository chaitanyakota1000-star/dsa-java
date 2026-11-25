package mathsforjava;
//finding the i th bit

public class finding_bit {
    public static void main(String[] args) {
        int num = 13;
        int index = 3;
        int res = find(num, index);
        System.out.println(res);
    }

    static int find(int num, int index) {
        int x = 1 << index - 1;
        if ((x & num) == 0) {
            return 0;
        }
        return 1;
    }
}
