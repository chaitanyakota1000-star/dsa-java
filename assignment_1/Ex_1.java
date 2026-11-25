package assignment_1;

public class Ex_1 {
    public static void main(String[] args) {

        int arr[] = { 1, 2, 3, -5, 6, 8 };
        int current_sum = arr[0];
        int max_element = arr[0];
        for (int i = 1; i < arr.length; i++) {
            current_sum = Math.max(arr[i], arr[i] + current_sum);
            max_element = Math.max(current_sum, max_element);

        }
        System.out.println(max_element);
    }

}
