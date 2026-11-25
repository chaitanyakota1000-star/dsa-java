package assignment_1;

import java.util.*;

public class Ex_10 {
    public static void main(String[] args) {
        int arr[] = { 34, 8, 10, 3, 2, 80, 30, 33, 1 };
        ArrayList<Integer> A = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    A.add(j - i);

                }
            }
        }
        System.out.println(Collections.max(A));
    }

}
