package trees;

public class BST_3 {

    static class Node {
        int value;
        Node right;
        Node left;
        int height;

        Node(int value) {
            this.value = value;
        }

        int getvalue() {
            return value;
        }
    }

    static Node root = null;

    static Node insert(int value) {
        root = insert(root, value);
        return root;
    }

    static Node insert(Node node, int value) {

        if (node == null) {
            return new Node(value);
        }

        if (node.value > value) {
            node.left = insert(node.left, value);
        } else {
            node.right = insert(node.right, value);
        }

        node.height = Math.max(
                height(node.left),
                height(node.right)) + 1;

        return node;
    }

    static void populate(int arr[]) {
        populate(arr, 0, arr.length);
    }

    static void populate(int arr[], int start, int end) {
        if (start >= end) {
            return;
        }
        int mid = start + (end - start) / 2;
        insert(arr[mid]);

        populate(arr, start, mid);
        populate(arr, mid + 1, end);
    }

    static int height(Node node) {

        if (node == null) {
            return -1;
        }

        return node.height;
    }

    static boolean is_empty() {
        return root == null;
    }

    static void display() {

        if (is_empty()) {
            return;
        }

        display(root, "");
    }

    static void display(Node node, String indent) {

        if (node == null) {
            return;
        }

        System.out.println(indent + node.getvalue());

        display(node.left,
                indent + "Left child of " + node.value + " : ");

        display(node.right,
                indent + "Right child of " + node.value + " : ");
    }

    static boolean is_balanced() {
        return is_balanced(root);
    }

    static boolean is_balanced(Node node) {

        if (node == null) {
            return true;
        }

        return Math.abs(
                height(node.left) - height(node.right)) <= 1
                && is_balanced(node.left)
                && is_balanced(node.right);
    }

    public static void main(String[] args) {

        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };

        populate(arr);

        System.out.println("Balanced: " + is_balanced());

        display();
    }
}