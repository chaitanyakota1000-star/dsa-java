package cyclic_sort;

public class missing_number {
    public static void main(String[] args) {

        int arr[] = { 3, 0, 1 };
        int res = sort(arr);
        System.out.println(res);

    }

    static int sort(int arr[]) {
        int i = 0;
        int len = arr.length;
        /*
         * while (i < len) {
         * if (arr[i] == i) {
         * i++;
         * } else if (arr[i] == len) {
         * i++;
         * } else {
         * swap(arr, i, arr[i]);
         * }
         * }
         */

        while (i < len) {
            int correct = arr[i];
            if (arr[i] < arr.length && arr[i] != arr[correct]) {
                swap(arr, i, arr[i]);
            } else {
                i++;
            }
        }

        int missing = missing_num(arr);

        return missing;

    }

    static int missing_num(int arr[]) {
        int j = 0;
        while (j < arr.length) {
            if (arr[j] == j) {
                j++;
            } else {
                return j;
            }
        }
        return arr.length;
    }

    static int[] swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        return arr;

    }

}
