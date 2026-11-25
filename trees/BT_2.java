package trees;

class Node {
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

public class BT_2 {
    static Node root = null;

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
        System.out.println(indent + node.getvalue());

        display(node.left, "Left child of " + indent + node.getvalue() + " : ");
        display(node.right, "Left child of " + indent + node.getvalue() + " : ");
    }
}
