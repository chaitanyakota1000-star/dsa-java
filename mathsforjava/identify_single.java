package mathsforjava;

//finding the single repeated number
public class identify_single {
    public static void main(String[] args) {
        int arr[] = { 2, 4, 3, 2, 4, 3, 6 };
        int res = identify(arr);
        System.out.println(res);
    }

    static int identify(int arr[]) {
        int ans = 0;
        for (int i : arr) {
            ans ^= i;
        }

        return ans;
    }

}
