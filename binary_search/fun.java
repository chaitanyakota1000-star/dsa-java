package binary_search;

import java.util.Arrays;

public class fun {
    public static void main(String[] args) {
        int arr[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };
        int target = 16;
        int res[] = search(arr, target);
        System.out.println(Arrays.toString(res));

    }

    static int[] binary_search(int matrix[][], int row, int cstart, int cend, int target) {

        while (cstart <= cend) {
            int cmid = cstart + (cend - cstart) / 2;
            if (matrix[row][cmid] == target) {
                return new int[] { row, cmid };
            }

            else if (matrix[row][cmid] > target) {
                cend = cmid - 1;
            } else {
                cstart = cmid + 1;
            }
        }
        return new int[] { -1, -1 };

    }

    static int[] search(int matrix[][], int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int rstart = 0;
        int rend = rows - 1;
        int cmid = cols / 2;

        if (rows == 1) {
            return binary_search(matrix, 0, 0, cols - 1, target);
        }

        while (rstart < (rend - 1)) {
            int rmid = rstart + (rend - rstart) / 2;

            if (matrix[rmid][cmid] == target) {
                return new int[] { rmid, cmid };
            }

            else if (matrix[rmid][cmid] > target) {
                rend = rmid;
            } else {
                rstart = rmid;

            }
        }
        if (matrix[rstart][cmid] == target) {
            return new int[] { rstart, cmid };
        }
        if (matrix[rstart + 1][cmid] == target) {
            return new int[] { rstart + 1, cmid };
        }

        if (matrix[rstart][cmid - 1] >= target) {
            return binary_search(matrix, rstart, 0, cmid - 1, target);
        }

        else if (matrix[rstart + 1][cmid - 1] >= target) {
            return binary_search(matrix, rstart + 1, 0, cmid - 1, target);
        } else if (matrix[rstart][cmid + 1] <= target && matrix[rstart][cols - 1] >= target) {
            return binary_search(matrix, rstart, cmid + 1, cols - 1, target);

        } else {
            return binary_search(matrix, rstart + 1, cmid + 1, cols - 1, target);
        }

    }
}
