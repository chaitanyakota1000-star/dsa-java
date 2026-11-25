package Linear_Search;

//question is to return the min value in the array

public class min_number {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 5, 3, 6, 4, -1 };
        int result = minimum_num(arr);
        System.out.println(result);

    }

    static int minimum_num(int arr[]) {
        int minimum_num = arr[0];
        for (int i = 1; i < arr.length; i++) {
            int element = arr[i];
            if (minimum_num > element) {
                minimum_num = arr[i];

            }
        }
        return minimum_num;

    }

}
