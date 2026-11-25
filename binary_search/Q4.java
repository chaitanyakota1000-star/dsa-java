package binary_search;

import java.util.*;

/*Given an array of integers nums sorted in ascending order, find the starting and ending position of a given target value.
If target is not found in the array, return [-1, -1].
You must write an algorithm with 0 (log n) runtime complexity.*/

public class Q4 {
    public static void main(String[] args) {
        int arr[] = { 5, 5, 6, 7, 7, 7, 8, 8, 10 };
        int target = 7;
        int res = first(arr, target);
        int res1 = last(arr, target);
        System.out.println(res);
        System.out.println(res1);
        int res2[] = { res, res1 };
        System.out.println(Arrays.toString(res2));

    }

    static int first(int arr[], int target) {
        int start = 0;
        int end = arr.length - 1;
        int ans = -1;

        if (target < arr[start]) {
            return -1;
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                end = mid - 1;
                ans = mid;

            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }

        }

        return ans;
    }

    static int last(int arr[], int target) {
        int start = 0;
        int end = arr.length - 1;
        int ans = 0;

        if (target > arr[end]) {
            return -1;
        }
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] < target) {
                start = mid + 1;

            } else if (arr[mid] == target) {
                ans = mid;
                start = mid + 1;

            } else {
                end = mid - 1;

            }

        }
        return ans;
    }
}
