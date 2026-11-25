package assignment_1;

import java.util.*;

public class Ex_2 {
    public static void main(String args[]) {
        int arr[] = { 8, 2, 4, 5, 3, 7, 1 };

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int R = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = R;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
        int res = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != i + 1) {
                System.out.println(i + 1);
                break;
            }

        }

    }

}
