package binary_search;
//infinite elements search

public class Q5 {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 4, 5, 6, 7, 9, 11, 14, 17, 19, 22, 25, 27, 30 };
        int target = 27;
        int res = search(arr, target);
        System.out.println(res);

    }

    static int search(int arr[], int target) {
        int start = 0;
        int end = 1;
        // increasing range
        while (target > arr[end]) {
            int newstart = end + 1;
            end = end * 2 + 1;
            start = newstart;
        }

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

}
// output is like because array is not infinite