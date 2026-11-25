package binary_search;

//ceiling of the java

public class Q1 {
    public static void main(String[] args) {
        int arr[] = { 2, 3, 5, 9, 14, 16, 18 };
        int target = 4;
        int res = search(arr, target);
        System.out.println(res);

    }

    static int search(int arr[], int target) {
        int start = 0;
        int end = arr.length - 1;
        int mid = 0;

        if (target > arr[end]) {
            return -1;
        }

        while (start <= end) {

            mid = start + (end - start) / 2;

            if (target == arr[mid]) {
                return arr[mid];
            }

            if (target > arr[mid]) {
                start = mid + 1;
            } else if (target < arr[mid]) {
                end = mid - 1;
            }

        }
        return arr[start];// not always start and mid is equal at the end
    }
}
