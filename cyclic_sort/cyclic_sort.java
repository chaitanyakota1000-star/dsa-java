package cyclic_sort;

import java.util.*;

public class cyclic_sort {

    public static void main(String[] args) {

        int arr[] = { 3, 5, 2, 1, 4 };
        int res[] = sort(arr);
        System.out.println(Arrays.toString(res));

    }

    static int[] sort(int arr[]) {
        int i = 0;
        int len = arr.length;
        while (i < len) {
            if (arr[i] == i + 1) {
                i++;
            } else {
                swap(arr, i, arr[i] - 1);
            }
        }
        return arr;
    }

    static int[] swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        return arr;
    }

}
