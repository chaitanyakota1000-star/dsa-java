package recursion;

import java.util.*;

public class question1 {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        print_it(arr);
    }

    static void print_it(int A[]) {
        if (A.length - 1 < 1) {
            return;
        }
        int temp[] = new int[A.length - 1];
        for (int i = 0; i < A.length - 1; i++) {
            int x = A[i] + A[i + 1];
            temp[i] = x;
        }

        print_it(temp);
        System.out.println(Arrays.toString(temp));

    }

}
