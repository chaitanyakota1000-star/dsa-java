package practise;

import java.util.*;

public class practise_question_1 {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        int k = 2;
        rotate(arr, k);
    }

    static void rotated_sort(int arr[], int k) {
        int remaining = arr.length - k;
        int ans[] = new int[arr.length];
        int count = 0;
        for (int i = remaining; i < arr.length; i++) {
            ans[count++] = arr[i];
        }
        for (int i = 0; i < remaining; i++) {
            ans[count++] = arr[i];
        }

        System.out.println(Arrays.toString(ans));
    }

    static void rotate(int nums[], int k) {
        int remaining = nums.length - k;
        int ans[] = new int[nums.length];
        int count = 0;
        for (int i = remaining; i < nums.length; i++) {
            ans[count++] = nums[i];
        }
        for (int i = 0; i < remaining; i++) {
            ans[count++] = nums[i];
        }

        System.out.println(Arrays.toString(ans));
    }

}
