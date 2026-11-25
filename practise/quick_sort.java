package practise;

import java.util.*;

public class quick_sort {
    public static void main(String args[]) {
        int arr[] = { 3, 7, 5, 4, 6, 9, 2, 1, 0 };
        int l = 0;
        int h = arr.length - 1;
        int ans[] = sort(arr, l, h);
        System.out.println(Arrays.toString(ans));
    }

    static int[] sort(int arr[], int l, int h) {
        int s = l;
        int e = h;
        int mid = s + (e - s) / 2;
        int p = mid;

        if (l >= h) {
            return arr;
        }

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
        sort(arr, l, e);
        sort(arr, s, e);

        return arr;
    }
}
