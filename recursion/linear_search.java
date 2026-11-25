package recursion;

public class linear_search {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 5, 8, 6, 9 };
        int target = 0;
        int index = 0;
        int res = find(arr, target, index);
        System.out.println(res);
    }

    static int find(int arr[], int target, int index) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return find(arr, target, ++index);

    }

}
