package assignment_1;

class Arrays_exp4 {
    public boolean arr_check(int arr[], int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return true;
                }

            }
        }
        return false;
    }
}

public class Ex_4 {
    public static void main(String[] args) {
        int arr[] = { 1, -2, 1, 0, 5 };

        Arrays_exp4 ex = new Arrays_exp4();
        System.out.println(ex.arr_check(arr, 0));

    }
}
