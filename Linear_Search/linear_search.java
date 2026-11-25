package Linear_Search;

class search {
    public int linearsearch(int arr[], int target) {
        for (int i = 0; i < arr.length; i++) {
            int element = arr[i];
            if (element == target) {
                return i;// returning element index
                // return arr[i];//returning element
            }
        }
        return -1;
    }
}

public class linear_search {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 29, 45 };
        search s = new search();
        int result = s.linearsearch(arr, 45);
        System.out.println(result);

    }
}
