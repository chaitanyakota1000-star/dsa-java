package binary_search;

//floor of a number

public class Q2 {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 5, 6, 8, 9 };
        int result = search(arr, 7);
        System.out.println(result);

    }

    static int search(int arr[], int target) {
        int start = 0;
        int end = arr.length - 1;

        if (target < arr[start]) {
            return -1;
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return arr[mid];
            }
            if (arr[mid] > target) {
                end = mid - 1;
            } else if (arr[mid] < target) {
                start = mid + 1;
            }
        }

        return arr[end];

    }

}
