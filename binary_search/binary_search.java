package binary_search;

//question is to find target element found in the array
public class binary_search {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 6, 8 };
        int target = 8;
        int result = search(arr, target);
        System.out.println(result);

    }

    static int search(int arr[], int target) {

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;
            if (target > arr[mid]) {
                start = mid + 1;

            } else if (target < arr[mid]) {
                end = mid - 1;
            }

            else {
                return mid;
            }
        }
        return -1;

    }

}
