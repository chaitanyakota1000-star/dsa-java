package Linear_Search;

//question is to find max  element in 2d array

public class LS_2d_maxvalue {
    public static void main(String[] args) {
        int arr[][] = {
                { 1, 2, 3, 4 },
                { 6, 7 },
                { 9, 8, 0 }
        };

        int res = search(arr);
        System.out.println(res);

    }

    static int search(int arr[][]) {
        int max = arr[0][0];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > max) {
                    max = arr[i][j];

                }
            }
        }
        return max;
    }
}
