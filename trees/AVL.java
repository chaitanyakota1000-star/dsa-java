package trees;

public class AVL {
    public static class Node {
        int value;
        Node left;
        Node right;
        int height;

        Node(int value) {
            this.value = value;
        }

        public int get_value() {
            return value;
        }

    }

    static Node root;

    static void insert(int value) {
        root = insert(root, value);
    }

    static Node insert(Node node, int value) {
        if (node == null) {
            node = new Node(value);
            return node;
        }
        if (node.value > value) {
            node.left = insert(node.left, value);
        } else {
            node.right = insert(node.right, value);
        }
        node.height = Math.max(height(node.right), height(node.left)) + 1;
        return rotate(node);
    }

    static Node rotate(Node node) {
        if (height(node.left) - height(node.right) > 1) {
            // left bulk
            if (height(node.left.left) - height(node.left.right) > 0) {
                // left-left
                return rightRotate(node);
            }
            if (height(node.left.left) - height(node.left.right) < 0) {
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }
        }
        if (height(node.left) - height(node.right) < -1) {
            // right bulk
            if (height(node.right.right) - height(node.right.left) > 0) {
                // right-right
                return leftRotate(node);
            }
            if (height(node.right.right) - height(node.right.left) < 0) {
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }
        }
        return node;
    }

    static Node rightRotate(Node node) {
        Node c = node.left;
        Node t = node.left.right;
        c.right = node;
        node.left = t;
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        c.height = Math.max(height(c.left), height(c.right)) + 1;
        return c;
    }

    static Node leftRotate(Node node) {
        Node c = node.right;
        Node t = node.right.left;
        node.right = t;
        c.left = node;
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        c.height = Math.max(height(c.left), height(c.right)) + 1;
        return c;
    }

    static int height(Node node) {
        if (node == null) {
            return -1;
        }
        return node.height;
    }

    static boolean is_balanced() {
        return is_balanced(root);
    }

    static boolean is_balanced(Node node) {
        if (node == null) {
            return true;
        }
        return Math.abs(height(node.left) - height(node.right)) <= 1 && is_balanced(node.left)
                && is_balanced(node.right);
    }

    static void display() {
        display(root, "");
    }

    static void display(Node node, String indent) {
        if (node == null) {
            return;
        }
        indent += node.value + " ";
        System.out.println(indent);
        display(node.left, indent);
        display(node.right, indent);
    }

    static boolean is_empty(Node node) {
        return node == null;
    }

    static void pretty_display() {
        pretty_display(root, 0);
    }

    static void pretty_display(Node node, int level) {
        if (node == null) {
            return;
        }
        pretty_display(node.right, level + 1);
        for (int i = 0; i < level; i++) {
            System.out.print("|\t\t");
        }
        System.out.println("|------->" + node.value);
        pretty_display(node.left, level + 1);
    }

    public static void main(String[] args) {
        int n = 100;
        for (int i = 0; i < n; i++) {
            insert(i);
        }
        System.out.println("Balanced: " + is_balanced());
        System.out.println("Height: " + height(root));
        pretty_display();
    }
}
