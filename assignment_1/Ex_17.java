package assignment_1;

import java.util.*;

public class Ex_17 {

    public static void main(String[] args) {

        char M1[][] = {
                { 'a', 'c', 'x' },
                { 'b', 'd', 'y' },
                { 'p', 'q', 'r' }
        };

        char M2[][] = {
                { 'a', 'b' },
                { 'c', 'd' }
        };

        int R = M1.length;
        int C = M1[0].length;

        int K = M2.length;

        char transpose[][] = new char[K][K];

        for (int i = 0; i < K; i++) {

            for (int j = 0; j < K; j++) {

                transpose[j][i] = M2[i][j];
            }
        }

        boolean found = false;

        for (int i = 0; i <= R - K; i++) {

            for (int j = 0; j <= C - K; j++) {

                boolean match = true;

                for (int r = 0; r < K; r++) {

                    for (int c = 0; c < K; c++) {

                        if (M1[i + r][j + c] != transpose[r][c]) {

                            match = false;
                            break;
                        }
                    }

                    if (!match) {
                        break;
                    }
                }

                if (match) {

                    found = true;

                    for (int r = 0; r < K; r++) {

                        for (int c = 0; c < K; c++) {

                            System.out.print(M2[r][c] + " ");
                        }

                        System.out.println();
                    }

                    return;
                }
            }
        }

        if (!found) {

            System.out.println("-1");
        }
    }
}