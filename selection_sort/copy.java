package selection_sort;

import java.util.Arrays;

public class copy {
    public static void main(String[] args) {
        int arr[] = { 4, 5, 1, 2, 3 };
        int res[] = selection_sort(arr);
        System.out.println(Arrays.toString(res));

    }

    static int[] selection_sort(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            int last = arr.length - i - 1;
            int max_index = max(arr, 0, last);
            swap(arr, max_index, last);
        }

        return arr;

    }

    static int max(int arr[], int start, int last) {
        int max = start;
        for (int i = 0; i < last; i++) {
            if (arr[start] < arr[i]) {
                max = i;
            }
        }
        return max;
    }

    static int[] swap(int arr[], int max_index, int last) {
        int temp = arr[max_index];
        arr[max_index] = arr[last];
        arr[last] = temp;
        return arr;
    }

}
