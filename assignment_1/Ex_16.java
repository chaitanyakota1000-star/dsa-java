package assignment_1;

import java.util.*;

public class Ex_16 {

    public static void main(String[] args) {

        int A1[] = { 1, 2, 3, 2, 1 };
        int A2[] = { 3, 2, 1, 4 };

        int maxLength = 0;
        int startIndex = 0;

        for (int i = 0; i < A1.length; i++) {

            for (int j = 0; j < A2.length; j++) {

                int k = 0;

                while (i + k < A1.length &&
                        j + k < A2.length &&
                        A1[i + k] == A2[j + k]) {

                    k++;
                }

                if (k > maxLength) {

                    maxLength = k;
                    startIndex = i;
                }
            }
        }

        for (int i = startIndex; i < startIndex + maxLength; i++) {

            System.out.print(A1[i] + " ");
        }
    }
}