package assignment_1;

import java.util.*;
import java.util.HashSet;

public class Ex_9 {
    public static void main(String[] args) {

        int arr[] = { 1, 2, 3, 2, 1, 4 };

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            if (set.contains(arr[i])) {
                set.remove(arr[i]);
            } else {
                set.add(arr[i]);
            }
        }

        ArrayList<Integer> I = new ArrayList<>(set);
        Collections.sort(I);

        System.out.println(I);

    }

}
