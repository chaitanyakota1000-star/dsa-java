package trees;

import java.util.*;

class Node {
    int value;
    Node right;
    Node left;
    int height;

    Node(int value) {
        this.value = value;
    }
}

public class BST {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int size = 5;

        for (int i = 0; i < size; i++) {
            insert(sc);
        }

        display();
    }

    static Node root = null;

    static void insert(Scanner sc) {

        System.out.println("Enter the value to insert:");
        int data = sc.nextInt();

        // First value becomes root
        if (root == null) {
            root = new Node(data);
        } else {
            insert(root, data);
        }
    }

    static Node insert(Node node, int data) {

        // Empty position found
        if (node == null) {
            return new Node(data);
        }

        // Smaller value → left
        if (data < node.value) {

            System.out.println(
                    "Inserting " + data + " at left of " + node.value);

            node.left = insert(node.left, data);
        }

        // Larger or equal value → right
        else {

            System.out.println(
                    "Inserting " + data + " at right of " + node.value);

            node.right = insert(node.right, data);
        }

        return node;
    }

    static void display() {
        display(root, 0);
    }

    static void display(Node node, int level) {

        if (node == null) {
            return;
        }

        // Root
        if (level == 0) {
            System.out.println(node.value);
        }

        // Other nodes
        else {

            for (int i = 0; i < level - 1; i++) {
                System.out.print("|\t\t");
            }

            System.out.println("|------>" + node.value);
        }

        // Left subtree
        display(node.left, level + 1);

        // Right subtree
        display(node.right, level + 1);
    }
}