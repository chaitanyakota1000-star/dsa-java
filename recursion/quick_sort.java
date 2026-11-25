package recursion;

import java.util.*;

public class quick_sort {
    public static void main(String[] args) {
        int arr[] = { 5, 3, 2, 6, 7, 9, 8 };
        int low = 0;
        int high = arr.length - 1;
        int ans[] = quick_sort(arr, low, high);
        System.out.println(Arrays.toString(ans));
    }

    static int[] quick_sort(int arr[], int low, int high) {

        if (low >= high) {
            return arr;
        }

        int s = low;
        int e = high;
        int mid = s + (e - s) / 2;
        int p = arr[mid];

        while (s <= e) {
            while (arr[s] < p) {
                s++;
            }
            while (arr[e] > p) {
                e--;
            }
            if (s <= e) {
                int temp = arr[s];
                arr[s] = arr[e];
                arr[e] = temp;
                s++;
                e--;
            }
        }

        quick_sort(arr, low, e);
        quick_sort(arr, s, high);

        return arr;
    }

}
