package Linear_Search;

public class even_numberofdigits {
    public static void main(String[] args) {
        int arr[] = { 123, 5324, 686766 };
        int res = search(arr);
        System.out.println(res);
    }

    static int search(int arr[]) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            int len = String.valueOf(arr[i]).length();// we need to convert int to string
            if (len % 2 == 0) {
                count++;
            }

        }
        return count;

    }

}
/*
 * for the integer digits we can also use while
 * while(i>0){
 * count++;
 * i=i/10;
 * }
 * it returns the count which is length
 */
