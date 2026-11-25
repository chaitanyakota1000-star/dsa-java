package mathsforjava;

//in an array of n repeating numbers find non repeating numbers
public class findig_non_reating {
    public static void main(String[] args) {
        int arr[] = { 1, 7, 1, 2, 2, 2, 3, 3, 3, 1 };
        int res = find(arr);
        System.out.println(res);
    }

    static int find(int arr[]) {
        int sum = 0;
        for (int i = 0; i <= arr.length - 1; i++) {
            sum += arr[i];

        }
        return sum % 3;
    }

}
