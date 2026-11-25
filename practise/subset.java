package practise;

import java.util.*;

public class subset {
    public static void main(String[] args) {
        String word = "abc";
        subsets("", word);
        ArrayList<String> ans = subsets_1("", word);
        int arr[] = { 1, 2, 3 };
        ArrayList<ArrayList<Integer>> output = subset_2(arr);
        System.out.println(output);
        System.out.println(ans);
    }

    static void subsets(String p, String word) {
        if (word.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = word.charAt(0);
        subsets(p + ch, word.substring(1));
        subsets(p, word.substring(1));
    }

    static ArrayList<String> subsets_1(String p, String word) {
        ArrayList<String> A = new ArrayList<>();
        if (word.isEmpty()) {
            A.add(p);
            return A;
        }
        char ch = word.charAt(0);
        ArrayList<String> L = subsets_1(p + ch, word.substring(1));
        ArrayList<String> R = subsets_1(p, word.substring(1));
        L.addAll(R);

        return L;
    }

    static ArrayList<ArrayList<Integer>> subset_2(int arr[]) {
        ArrayList<ArrayList<Integer>> outer = new ArrayList<ArrayList<Integer>>();
        outer.add(new ArrayList<>());// add emptpy

        for (int j : arr) {
            int n = outer.size();
            for (int i = 0; i < n; i++) {
                ArrayList<Integer> inner = new ArrayList<>(outer.get(i));
                inner.add(j);
                outer.add(inner);
            }

        }
        return outer;
    }

}
