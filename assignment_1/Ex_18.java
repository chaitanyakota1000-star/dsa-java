package assignment_1;

public class Ex_18 {

    public static void main(String[] args) {

        int arr[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };

        int R = arr.length;
        int C = arr[0].length;

        int X = 2;
        int Y = 2;

        for (int i = 0; i <= R - X; i += X) {

            for (int j = 0; j <= C - Y; j += Y) {

                int sum = 0;

                for (int r = i; r < i + X; r++) {

                    for (int c = j; c < j + Y; c++) {

                        sum += arr[r][c];
                    }
                }

                System.out.print(sum + " ");
            }
        }
    }
}