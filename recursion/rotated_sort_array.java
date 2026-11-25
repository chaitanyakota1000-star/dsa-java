package recursion;

public class rotated_sort_array {
    public static void main(String[] args) {

        int arr[] = { 5, 6, 7, 8, 9, 1, 2, 3 };
        int target = 7;
        int start = 0;
        int end = arr.length - 1;
        int res = search(arr, target, start, end);
        System.out.println(res);
    }

    static int search(int arr[], int target, int start, int end) {
        int mid = start + (end - start) / 2;

        if (start > end) {
            return -1;
        }
        if (target == arr[mid]) {
            return mid;
        }
        if (arr[start] <= arr[mid]) {
            if (target >= arr[start] && target <= arr[mid]) {
                return search(arr, target, start, mid - 1);
            } else {
                return search(arr, target, mid + 1, end);
            }
        } else {
            if (target >= arr[mid] && target <= end) {
                return search(arr, target, mid + 1, end);
            } else {
                return search(arr, target, start, end - 1);
            }
        }

    }
}
