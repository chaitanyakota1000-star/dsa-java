package binary_search;
//duplicates in the circular array

public class Q10 {
    public static void main(String[] args) {
        int arr[] = { 3, 3, 3, 4, 5, 6, 0, 1, 2, 2 };
        int target = 5;
        int res = search(arr, target);
        System.out.println(res);

    }

    static int search(int arr[], int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (arr[start] == arr[mid] && arr[end] == arr[mid]) {
                start++;
                end--;

            }

            else if (arr[mid] < arr[start]) {
                if (arr[mid] < target && arr[end] >= target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            } else {
                if (arr[mid] >= arr[start]) {
                    if (arr[mid] > target && arr[start] <= target) {
                        end = mid - 1;
                    } else {
                        start = mid + 1;
                    }
                }
            }

        }
        return -1;
    }

}
