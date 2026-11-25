package trees;

import java.util.*;

class Node {
    int value;
    Node left;
    Node right;

    Node(int value) {
        this.value = value;
    }
}

public class basic {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        populate(sc);
        // display();
        pretty_display();

    }

    static Node root;

    static void populate(Scanner sc) {
        System.out.println("enter the value of root");
        root = new Node(sc.nextInt());
        populate(sc, root);
    }

    static void populate(Scanner sc, Node node) {

        System.out.println("should we enter the value to left of (say true or false): " + node.value);
        boolean left = sc.nextBoolean();
        if (left) {
            node.left = new Node(sc.nextInt());
            populate(sc, node.left);
        }

        System.out.println("should we enter the value to right of (say true or false): " + node.value);
        boolean right = sc.nextBoolean();
        if (right) {
            node.right = new Node(sc.nextInt());
            populate(sc, node.right);
        }

    }

    static void display() {
        display(root, "");
    }

    static void display(Node root, String intent) {
        if (root == null) {
            return;
        }
        System.out.println(intent + root.value);

        display(root.left, intent + "\t");
        display(root.right, intent + "\t");
    }

    static void pretty_display() {
        pretty_display(root, 0);
    }

    static void pretty_display(Node root, int level) {
        if (root == null) {
            return;
        }
        pretty_display(root.left, level + 1);
        if (level == 0) {
            System.out.println(root.value);

        } else {
            for (int i = 0; i < level - 1; i++) {
                System.out.print("|\t\t");
            }
            System.out.println("|------->" + root.value);
        }
        pretty_display(root.right, level + 1);
    }

}
