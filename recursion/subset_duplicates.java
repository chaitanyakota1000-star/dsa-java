package recursion;

import java.util.*;

public class subset_duplicates {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 2 };
        arr = sort(arr);
        ArrayList<ArrayList<Integer>> ans = subset(arr);
        System.out.println(ans);
    }

    static ArrayList<ArrayList<Integer>> subset(int arr[]) {
        ArrayList<ArrayList<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        int len = arr.length;
        int start = 0;
        int end = 0;
        for (int i = 0; i < len; i++) {
            int n = outer.size();
            start = 0;
            if (i > 0 && arr[i] == arr[i - 1]) {
                start = end + 1;
            }
            end = n - 1;

            for (int j = start; j < n; j++) {
                ArrayList<Integer> inner = new ArrayList<>(outer.get(j));
                inner.add(arr[i]);
                outer.add(inner);
            }
        }

        return outer;
    }

    static int[] sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - j - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }

        }
        return arr;
    }
}
