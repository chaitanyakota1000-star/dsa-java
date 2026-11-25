package recursion;

import java.util.*;

public class merge_sort_2 {
    // Main function that initiates the sorting
    public static void mergeSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return; // Base case: already sorted
        }
        sort(arr, 0, arr.length - 1);
    }

    // Recursive function that divides the array boundaries
    private static void sort(int[] arr, int left, int right) {
        if (left < right) {
            // Find the middle point
            int mid = left + (right - left) / 2;

            // 1. DIVIDE: Split left and right halves via the call stack
            sort(arr, left, mid);
            sort(arr, mid + 1, right);

            // 2. CONQUER: Merge the sorted halves on the way back up
            merge(arr, left, mid, right);
        }
    }

    // The O(n) merge method with pointer tracking
    private static void merge(int[] arr, int left, int mid, int right) {
        // Find sizes of two subarrays to be merged
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Create temporary copy arrays
        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        // Copy data over to the temporary arrays
        for (int i = 0; i < n1; ++i)
            leftArray[i] = arr[left + i];
        for (int j = 0; j < n2; ++j)
            rightArray[j] = arr[mid + 1 + j];

        // Initialize tracking pointers for left, right, and merged arrays
        int leftPointer = 0;
        int rightPointer = 0;
        int mergedPointer = left; // Starts at 'left' boundary of original array

        // Compare elements at both pointers step-by-step
        while (leftPointer < n1 && rightPointer < n2) {
            if (leftArray[leftPointer] <= rightArray[rightPointer]) {
                arr[mergedPointer] = leftArray[leftPointer];
                leftPointer++;
            } else {
                arr[mergedPointer] = rightArray[rightPointer];
                rightPointer++;
            }
            mergedPointer++;
        }

        // Copy remaining elements of leftArray[] if any
        while (leftPointer < n1) {
            arr[mergedPointer] = leftArray[leftPointer];
            leftPointer++;
            mergedPointer++;
        }

        // Copy remaining elements of rightArray[] if any
        while (rightPointer < n2) {
            arr[mergedPointer] = rightArray[rightPointer];
            rightPointer++;
            mergedPointer++;
        }
    }

    // Test driver
    public static void main(String[] args) {
        int[] unsortedData = { 7, 4, 8, 2, 5, 1, 6, 3 };
        System.out.println("Original Array: " + Arrays.toString(unsortedData));

        mergeSort(unsortedData);
        System.out.println("Sorted Array:   " + Arrays.toString(unsortedData));
    }
}