package recursion;

import java.util.Arrays;

public class bubble_sort {
    public static void main(String[] args) {
        int arr[] = { 4, 3, 2, 1 };

        // i starts at the last index (3), representing the unsorted boundary
        find(arr, arr.length - 1, 0);
    }

    static void find(int arr[], int i, int j) {
        // Base Case: When the boundary shrinks to 0, the entire array is sorted
        if (i == 0) {
            System.out.println("Final Sorted Array: " + Arrays.toString(arr));
            return;
        }

        // Inner Loop Replacement: Scan horizontally using adjacent pairs
        if (j < i) {
            // Compare adjacent neighbors (j and j + 1)
            if (arr[j] > arr[j + 1]) {
                // Swap them if they are out of order
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }

            // i stays the same! We increment j to move to the next adjacent pair
            find(arr, i, j + 1);

        } else {
            // End of Pass: The largest element has successfully bubbled up to index i.
            // Move the boundary left (i - 1) and reset j back to 0 for the next pass.
            find(arr, i - 1, 0);
        }
    }
}
