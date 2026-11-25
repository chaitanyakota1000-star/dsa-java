package binary_search;

public class Q9_app2 {

    public static void main(String[] args) {

        int arr[] = { 4, 5, 6, 7, 0, 1, 2 };

        int target = 1;

        int ans = search(arr, target);

        System.out.println(ans);
    }

    static int search(int arr[], int target) {

        int pivot = pivot(arr);

        // target is pivot
        if (arr[pivot] == target) {
            return pivot;
        }

        // search left side
        if (target >= arr[0]) {
            return binarySearch(arr, target, 0, pivot - 1);
        }

        // search right side
        return binarySearch(arr, target, pivot + 1, arr.length - 1);
    }

    static int pivot(int arr[]) {

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            // pivot found
            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }

            // pivot on left side
            if (arr[start] > arr[mid]) {
                end = mid - 1;
            }

            // pivot on right side
            else {
                start = mid + 1;
            }
        }

        return -1;
    }

    static int binarySearch(int arr[],
            int target,
            int start,
            int end) {

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            else if (arr[mid] < target) {
                start = mid + 1;
            }

            else {
                end = mid - 1;
            }
        }

        return -1;
    }
}