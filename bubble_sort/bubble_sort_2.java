package bubble_sort;

import java.util.Arrays;

public class bubble_sort_2 {
    public static void main(String[] args) {
        int arr[] = { 3, 1, 5, 4, 2 };
        int res[] = sort(arr);
        System.out.println(Arrays.toString(res));

    }

    static int[] sort(int arr[]) {

        for (int i = 0; i < arr.length - 1; i++) {
            boolean swapped = false;
            for (int j = 1; j < arr.length; j++) {
                if (arr[j] < arr[j - 1]) {
                    int temp = arr[j - 1];
                    arr[j - 1] = arr[j];
                    arr[j] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }

        return arr;
    }

}
