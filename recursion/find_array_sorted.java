package recursion;

public class find_array_sorted {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 4, 5, 7, 8, 9 };
        int index = 0;
        boolean res = find(arr, index);
        System.out.println(res);
    }

    static boolean find(int arr[], int index) {
        if (index == arr.length - 1) {
            return true;
        }
        if (arr[index] > arr[index + 1]) {
            return false;
        }
        return find(arr, ++index);
    }

}
