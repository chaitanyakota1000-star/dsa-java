package Linear_Search;

import java.util.*;

//question is to search the element in 2d array

public class linearsearch_in_2d {
    public static void main(String[] args) {
        int arr[][] = {
                { 1, 2, 3, 4 },
                { 6, 7 },
                { 9, 8, 0 }
        };
        int target = 0;
        int[] res = search(arr, target);
        System.out.println(Arrays.toString(res));

    }

    static int[] search(int arr[][], int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] { -1, -1 };
    }
}
