package assignment_1;

import java.util.*;

public class Ex_15 {

    public static void main(String[] args) {

        int arr[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };

        int R = arr.length;
        int C = arr[0].length;

        int maxSize = Math.min(R, C);

        for (int size = 1; size <= maxSize; size++) {

            System.out.println("Square Size: " + size);

            for (int i = 0; i <= R - size; i += size) {

                for (int j = 0; j <= C - size; j += size) {

                    for (int r = i; r < i + size; r++) {

                        for (int c = j; c < j + size; c++) {

                            System.out.print(arr[r][c] + " ");
                        }

                        System.out.println();
                    }

                    System.out.println();
                }
            }
        }
    }
}