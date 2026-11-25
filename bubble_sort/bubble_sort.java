package bubble_sort;

import java.util.*;

//this is type-1

public class bubble_sort {
    public static void main(String[] args) {
        int arr[] = { 3, 1, 5, 4, 2 };
        int res[] = sort(arr);
        System.out.println(Arrays.toString(res));

    }

    static int[] sort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int s = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = s;
                }
            }
        }
        return arr;
    }

}
