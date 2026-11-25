package class_dsa;

public class l_s {
    public static void main(String[] args) {
        int target = 0;
        int arr[] = { 1, 2, 3, 4, 5 };
        int res = linear_search(arr, target);
        System.out.println(res);
    }

    static int linear_search(int arr[], int target) {
        for (int i = 0; i <= arr.length - 1; i++) {
            if (arr[i] == target) {
                return i;
            } else {
                continue;
            }
        }
        return -1;

    }

}
