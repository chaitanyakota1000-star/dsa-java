package assignment_1;

import java.util.*;

public class Ex_13 {
    public static void main(String[] args) {
        int arr[] = { 2, 2, 2, 2 };

        HashSet<Integer> H = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            H.add(arr[i]);
        }
        ArrayList<Integer> I = new ArrayList<>(H);
        Collections.sort(I);
        System.out.println(I);
    }

}
