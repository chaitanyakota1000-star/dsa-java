package binary_search;

//rotated sorted array approch 1
public class Q9 {
    public static void main(String[] args) {
        int arr[] = { 3, 4, 5, 6, 7, 0, 1, 2 };
        int target = 1;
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

            if (arr[start] < arr[mid]) {// left side sorting
                if (target >= arr[start] && target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }

            } else {
                if (target >= arr[mid] && target < arr[end]) {
                    start = mid + 1;
                }

                else {
                    end = mid - 1;
                }
            }
        }
        return -1;

    }
}
