package binary_search;
//mountain search

public class Q7 {
    public static void main(String[] args) {
        int arr[] = { 1, 3, 4, 5, 8, 6, 4, 2 };
        int target = 2;
        int res = search(arr, target);
        System.out.println(res);

    }

    static int search(int arr[], int target) {
        int start = 0;
        int end = arr.length - 1;
        int mid = 0;
        while (start < end) {
            mid = start + (end - start) / 2;
            if (arr[mid] < arr[mid + 1]) {
                start = mid + 1;
            } else if (arr[mid] > arr[mid + 1]) {
                end = mid;
            }
        }
        int peak = start;

        int first = ascening(arr, target, peak);
        if (first != -1) {
        }
        return descending(arr, target, peak);
    }

    static int ascening(int arr[], int target, int peak) {
        int start = 0;
        int end = peak;
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] < target) {
                start = mid + 1;
            } else if (arr[mid] > target) {
                end = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;

    }

    static int descending(int arr[], int target, int peak) {
        int start = peak + 1;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] < target) {
                end = mid - 1;
            } else if (arr[mid] > target) {
                start = mid + 1;
            } else {
                return mid;
            }

        }
        return -1;

    }

}
