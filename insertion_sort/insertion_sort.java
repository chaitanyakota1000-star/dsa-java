package insertion_sort;

import java.util.*;

public class insertion_sort {
    public static void main(String[] args) {
        int arr[] = { 5, 3, 4, 1, 2 };
        int res[] = insertion_sort(arr);
        System.out.println(Arrays.toString(res));

    }

    static int[] insertion_sort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) { // i<=n-2 if it is greater the j will be out of bound because of
                                                   // i=j+1
            for (int j = i + 1; j > 0; j--) {// j>0 because if it is equal to 0 then j-1 is negative
                if (arr[j] < arr[j - 1]) {
                    swap(arr, j);// swap will take place
                } else {
                    break;// if j is greater than j-1 then element below the j are already sorted so no
                          // need to check
                }
            }
        }
        return arr;
    }

    static int[] swap(int arr[], int j) {// same the swap conditions
        int temp = arr[j - 1];
        arr[j - 1] = arr[j];
        arr[j] = temp;
        return arr;
    }

}
