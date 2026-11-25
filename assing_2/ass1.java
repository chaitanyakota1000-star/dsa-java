package assing_2;

import java.util.*;

public class ass1 {

    public static void main(String[] args) {
        int arr[] = { 10, 5, 4, 3, 48, 6, 2, 33, 53, 10 };

        int ans = k_element(arr, 4);
        System.out.println(ans);

    }

    static int k_element(int arr[], int k) {

        HashSet<Integer> S = new HashSet<>();

        for (int i : arr) {
            S.add(i);
        }

        ArrayList<Integer> A = new ArrayList<>(S);
        Collections.sort(A);
        return A.get(k - 1);

    }

}
