package practise;

public class pivot {
    public static void main(String[] args) {

        int arr[] = { 4, 5, 6, 7, 1, 2, 3 };
        int res = find_pivot(arr);
        System.out.println(res);
    }

    static int find_pivot(int arr[]) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }
            if (arr[start] > arr[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }

        }
        return -1;
    }

}
