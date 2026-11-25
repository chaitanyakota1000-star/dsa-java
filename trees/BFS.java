package trees;

import java.util.ArrayList;

public class BFS {

    // queue implementation
    static class queue {
        Node data[];
        static final int default_size = 10;
        int size = 0;

        public queue() {
            this(default_size);
        }

        public queue(int size) {
            this.data = new Node[size];
        }

        int ptr = -1;

        public void insert(Node value) throws Exception {
            if (isFull()) {
                throw new Exception();
            }
            ptr++;
            data[ptr] = value;
            size++;
        }

        public Node pop() throws Exception {
            if (isEmpty()) {
                throw new Exception();
            }
            Node removed = data[0];
            for (int i = 1; i < data.length; i++) {
                data[i - 1] = data[i];
            }
            ptr--;
            size--;
            return removed;
        }

        public boolean isEmpty() {
            return ptr == -1;
        }

        public boolean isFull() {
            return size == data.length - 1;
        }
    }

    // create a Node structure
    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    // create a tree
    static Node create(int arr[], int index) {
        if (index >= arr.length) {
            return null;
        }
        Node N = new Node(arr[index]);
        N.left = create(arr, 2 * index + 1);
        N.right = create(arr, 2 * index + 2);

        return N;

    }

    static queue Q = new queue();

    static ArrayList<ArrayList<Integer>> fsL(Node root) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        try {
            Q.insert(root);
        } catch (Exception e) {
            System.out.println(e);
        }
        fs(result);

        return result;
    }

    static void fs(ArrayList<ArrayList<Integer>> result) {
        ArrayList<Integer> L = new ArrayList<>();

        if (Q.isEmpty()) {
            // removed the element
            return;
        }
        int no_level = Q.size;
        for (int i = 0; i < no_level; i++) {
            try {
                Node removed = Q.pop();
                L.add(removed.value);
                if (removed.left != null) {
                    Q.insert(removed.left);
                }
                if (removed.right != null) {
                    Q.insert(removed.right);
                }

            } catch (Exception e) {
                System.out.println(e);
            }

        }
        result.add(L);
        fs(result);

    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11 };
        Node root = create(arr, 0);

        // try {
        // Q.insert(root);

        // } catch (Exception e) {
        // System.out.println(e);
        // }

        ArrayList<ArrayList<Integer>> X = fsL(root);
        System.out.println(X);

    }

}
