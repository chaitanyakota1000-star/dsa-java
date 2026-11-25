package practise;

import java.util.*;

public class merge_sort {
    public static void main(String[] args) {
        int arr[] = { 5, 8, 9, 3, 7, 2 };
        int ans[] = sort(arr);
        System.out.println(Arrays.toString(ans));
    }

    static int[] sort(int arr[]) {
        if (arr.length == 1) {
            return arr;
        }
        int mid = arr.length / 2;
        int left[] = sort(Arrays.copyOfRange(arr, 0, mid));
        int right[] = sort(Arrays.copyOfRange(arr, mid, arr.length));

        return merge(left, right);
    }

    static int[] merge(int left[], int right[]) {
        int mix[] = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] > right[j]) {
                mix[k++] = right[j++];
            } else {
                mix[k++] = left[i++];
            }
        }
        while (i < left.length) {
            mix[k++] = left[i++];
        }
        while (j < right.length) {
            mix[k++] = right[j++];
        }

        return mix;
    }
}
