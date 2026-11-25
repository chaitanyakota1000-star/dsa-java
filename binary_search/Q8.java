package binary_search;
//rotated sorted array

public class Q8 {
    public static void main(String[] args) {
        int arr[] = { 3, 4, 5, 6, 7, 0, 1, 2 };
        int res = search(arr);
        System.out.println(res);

    }

    static int search(int arr[]) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid + 1]) {
                return arr[mid];
            }
            if (arr[mid] <= arr[start]) {
                end = mid - 1;
            } else if (arr[mid] > arr[start]) {
                start = mid + 1;
            }

        }
        return arr[start];
    }
}
// /*if arr[mid] is less than arr[start] then we need to
// move to left so we decarese the space thats why end=mid-1
// when it greater then pivot is after the mid so start is mid+1 */