package assignment_1;

import java.util.*;

public class Ex_14 {

    public static void main(String[] args) {

        int arr[] = { 1, 2, 3, 4, 5 };

        int K = 2;

        int n = arr.length;

        int size = n - 1;

        K = K % size;

        int temp[] = new int[size];

        int index = 0;

        for (int i = size - K + 1; i < n; i++) {

            temp[index++] = arr[i];
        }

        for (int i = 1; i <= size - K; i++) {

            temp[index++] = arr[i];
        }

        index = 0;

        for (int i = 1; i < n; i++) {

            arr[i] = temp[index++];
        }

        System.out.println(Arrays.toString(arr));
    }
}