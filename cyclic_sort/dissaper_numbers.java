package cyclic_sort;

import java.util.*;

public class dissaper_numbers {
    public static void main(String[] args) {
        int arr[] = { 7, 3, 2, 4, 8, 2, 3, 1 };
        ArrayList<Integer> res = sort(arr);
        System.out.println(res);

    }

    static ArrayList sort(int arr[]) {
        int i = 0;

        while (i < arr.length) {
            int correct = arr[i] - 1;
            if (arr[i] == arr[correct]) {
                i++;
            }

            else {
                swap(arr, i, arr[i] - 1);
            }
        }

        return dissaper_number(arr);
    }

    static ArrayList dissaper_number(int arr[]) {
        ArrayList<Integer> A = new ArrayList<>();
        int k = 0;

        int j = 0;
        while (j < arr.length) {
            if (arr[j] == j + 1) {
                j++;

            } else {
                A.add(j + 1);
                j++;
            }
        }
        return A;
    }

    static int[] swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        return arr;
    }

}
