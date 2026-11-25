package assignment_1;

import java.util.*;

public class Ex_5 {
    public static void main(String args[]) {
        int arr[] = { 6, 1, 8, 0, 4, -9, -1, -10, -6, -5 };

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        HashSet<String> set = new HashSet<>();
        // hashset is used to remove the duplicates in the set

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == 0) {
                    int min_element = Math.min(arr[i], arr[j]);
                    int max_element = Math.max(arr[i], arr[j]);

                    set.add("[" + min_element + "," + max_element + "]");
                }
            }
        }

        System.out.println(set);

    }

}
