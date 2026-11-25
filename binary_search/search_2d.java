
package binary_search;

//search in 2d array matrix is sorted in rows and columns

import java.util.*;

public class search_2d {

    public static void main(String[] args) {
        int arr[][] = {
                { 10, 20, 30, 40 },
                { 11, 25, 35, 45 },
                { 28, 29, 37, 49 },
                { 33, 34, 38, 50 }
        };
        int target = 37;
        int[] res = search(arr, target);
        System.out.println(Arrays.toString(res));

    }

    static int[] search(int arr[][], int target) {
        int rows = 0;
        int cols = arr[rows].length - 1;

        while (rows < arr.length && cols >= 0) {
            if (arr[rows][cols] == target) {
                return new int[] { rows, cols };

            }
            if (arr[rows][cols] > target) {
                cols--;
            } else {
                rows++;
            }
        }
        return new int[] { -1, -1 };
    }

}
