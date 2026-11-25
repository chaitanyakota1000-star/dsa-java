package recursion;

public class binary_search {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        int target = 4;
        int res = search(arr, target, 0, arr.length - 1);
        System.out.println(res);
    }

    static int search(int arr[], int target, int start, int end) {
        if (start > end) {// if start greather than end then we need to end comparisions
            return -1;
        }
        if (start <= end) {
            int mid = start + (end - start) / 2;
            if (target < arr[mid]) {
                end = mid - 1;

            } else if (target == arr[mid]) {
                return mid;

            } else {
                start = mid + 1;
            }
            return search(arr, target, start, end);

        }

        return start;
    }

}
