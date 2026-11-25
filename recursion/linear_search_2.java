package recursion;

import java.util.*;

public class linear_search_2 {
    public static void main(String[] args) {
        int arr[] = { 2, 4, 5, 6, 8 };
        int target = 8;
        int index = 0;
        ArrayList<Integer> A = find(arr, index, arr.length, target, new ArrayList<>());
        System.out.println(A);
    }

    static ArrayList<Integer> find(int arr[], int index, int end, int target, ArrayList<Integer> list) {
        if (index == end) {
            return list;
        }
        if (arr[index] == target) {
            list.add(index);
        }
        return find(arr, ++index, end, target, list);
    }
}
