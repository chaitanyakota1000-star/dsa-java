package selection_sort;

import java.util.*;

public class selection_sort {
    public static void main(String[] args) {
        int arr[] = { 4, 5, 1, 2, 3 };
        int res[] = selection(arr);
        System.out.println(Arrays.toString(res));

    }

    static int[] selection(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            int last = arr.length - i - 1;
            int maxindex = find_max(arr, 0, last);
            swap(arr, maxindex, last);

        }
        return arr;

    }

    static void swap(int arr[], int max, int last) {
        int temp = arr[max];
        arr[max] = arr[last];
        arr[last] = temp;
    }

    static int find_max(int arr[], int start, int last) {
        int max = start;
        for (int i = start; i <= last; i++) {
            if (arr[max] < arr[i]) {
                max = i;
            }
        }
        return max;
    }

}
