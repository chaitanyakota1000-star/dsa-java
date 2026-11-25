package assignment_dsa.trees_1;

import java.util.*;

public class q2 {
    static int[] preorder;
    static int[] inorder;

    static void postorder(int ps, int pe, int is, int ie) {

        if (ps > pe || is > ie) {
            return;
        }

        int root = preorder[ps];
        int index = is;
        while (inorder[index] != root) {
            index++;
        }
        int left_length = index - is;
        postorder(ps + 1, ps + left_length, is, index - 1);
        postorder(ps + left_length + 1, pe, index + 1, ie);
        System.out.print(root + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        preorder = new int[n];
        inorder = new int[n];
        for (int i = 0; i < n; i++) {
            preorder[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            inorder[i] = sc.nextInt();
        }
        postorder(0, n - 1, 0, n - 1);
    }

}
