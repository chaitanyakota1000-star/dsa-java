package assignment_1;

class Arr_check {
    public void check_A(int arr[][], int N, int M, int x1, int x2, int y1, int y2) {
        int sum = 0;
        for (int i = x1 - 1; i <= x2 - 1; i++) {
            for (int j = y1 - 1; j <= y2 - 1; j++) {
                sum += arr[i][j];

            }

        }
        System.out.println(sum);
    }

}

public class Ex_6 {
    public static void main(String args[]) {
        int arr[][] = {
                { 1, 2, 3, 4, 5, 6 },
                { 7, 8, 9, 10, 11, 12 },
                { 13, 14, 15, 16, 17, 18 },
                { 19, 20, 21, 22, 23, 24 },
                { 25, 26, 27, 28, 29, 30 }
        };
        Arr_check A = new Arr_check();
        A.check_A(arr, 5, 6, 3, 4, 4, 5);

    }

}
