package assignment_1;

import java.util.*;

class Node {

    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

class BinaryTree {

    public void levelOrder(Node root) {

        Queue<Node> q = new LinkedList<>();

        q.add(root);

        while (!q.isEmpty()) {

            Node current = q.poll();

            System.out.print(current.data + " ");

            if (current.left != null) {
                q.add(current.left);
            }

            if (current.right != null) {
                q.add(current.right);
            }
        }
    }
}

public class Ex_8 {

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        BinaryTree bt = new BinaryTree();

        bt.levelOrder(root);
    }
}