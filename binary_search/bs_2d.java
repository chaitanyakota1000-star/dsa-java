package binary_search;

import java.util.*;

public class bs_2d {

    public static void main(String[] args) {
        int arr[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };
        int target = 11;
        int res[] = search(arr, target);
        System.out.println(Arrays.toString(res));

    }

    static int[] binarySearch(int matrix[][], int row, int cstart, int cend, int target) {
        // search in the given row with start and end of the column to find the target
        while (cstart <= cend) {
            int mid = cstart + (cend - cstart) / 2;
            if (matrix[row][mid] == target) {
                return new int[] { row, mid };
            }

            if (matrix[row][mid] > target) {
                cend = mid - 1;
            } else {
                cstart = mid + 1;

            }
        }

        return new int[] { -1, -1 };
    }

    static int[] search(int matrix[][], int target) {
        // used to decrease the search space
        int rows = matrix.length;
        int cols = matrix[0].length;

        if (rows == 1) {
            return binarySearch(matrix, 0, 0, cols - 1, target);
        }

        int rstart = 0;
        int rend = rows - 1;
        int cmid = cols / 2;

        while (rstart < (rend - 1)) {// using because of to decarase the search space with removing rows
            int rmid = rstart + (rend - rstart) / 2;
            if (matrix[rmid][cmid] == target) {
                return new int[] { rmid, cmid };
            }
            if (matrix[rstart][cmid] > target) {
                rend = rmid;
            } else {
                rstart = rmid;
            }
        } // at the end of the loop only two rows will be there remaining all are
          // eliminated

        // first quandrand
        if (target <= matrix[rstart][cmid - 1]) {
            return binarySearch(matrix, rstart, 0, cmid - 1, target);

        }
        // second quandrand
        else if (target <= matrix[rstart + 1][cmid - 1]) {
            return binarySearch(matrix, rstart + 1, 0, cmid - 1, target);

        }
        // third quandrand
        else if (target >= matrix[rstart][cmid + 1] && target <= matrix[rstart][cols - 1]) {
            return binarySearch(matrix, rstart, cmid + 1, cols - 1, target);

        }
        // 4th quandrand
        else {
            return binarySearch(matrix, rstart + 1, cmid + 1, cols - 1, target);

        }
    }

}
