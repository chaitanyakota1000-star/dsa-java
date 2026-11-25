package recursion;

import java.util.*;

public class min_max {
    public static void main(String[] args) {
        int arr[] = { 1, 4, 3, -5, -4, 8, 6 };
        int nums[] = { 12, 3, 15, 7, 9 };
        find(nums);
    }

    static void find(int arr[]) {
        int max = arr[0];
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        int x[] = new int[2];
        x[0] = min;
        x[1] = max;
        System.out.println(Arrays.toString(x));
    }
}
