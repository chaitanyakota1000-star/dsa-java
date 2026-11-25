package Linear_Search;

//question is search in the range of index from-- to index ---.

public class search_inrange {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 6, 4, 5 };
        int target = 6;
        int start = 0;
        int end = 3;

        boolean result = search(arr, target, start, end);
        System.out.println(result);

    }

    static boolean search(int arr[], int target, int start, int end) {
        for (int i = start; i <= end; i++) {
            int element = arr[i];
            if (element == target) {
                return true;
            }
        }
        return false;

    }

}
