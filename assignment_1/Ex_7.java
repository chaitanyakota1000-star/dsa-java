package assignment_1;

import java.util.*;

class rotate {
    public void rotate_method(int arr[], int d) {

        int count = 0;

        int arr1[] = new int[arr.length];

        for (int i = d; i < arr.length; i++) {

            arr1[count++] = arr[i];

        }
        for (int i = 0; i < d; i++) {
            arr1[count++] = arr[i];

        }

        System.out.println(Arrays.toString(arr1));

    }
}

public class Ex_7 {
    public static void main(String args[]) {
        int arr[] = { 2, 4, 6, 8, 10, 12, 14, 16, 18, 20 };
        rotate r = new rotate();
        r.rotate_method(arr, 3);
    }

}
