package practise;

public class bst_avl {
    static class Node {
        int val;
        Node left;
        Node right;
        int height;

        Node(int val) {
            this.val = val;
        }
    }

    static Node insert(Node node, int val) {
        if (node == null) {
            return new Node(val);
        }
        if (node.val > val) {
            node.left = insert(node.left, val);
        } else {
            node.right = insert(node.right, val);
        }
        node.height = Math.max(height(node.left), height(node.right)) + 1;

        return rotate(node);
    }

    static int height(Node node) {
        if (node == null) {
            return -1;
        }
        return node.height;
    }

    static boolean is_balanced(Node root) {
        if (root == null) {
            return true;
        }
        return Math.abs(height(root.right) - height(root.left)) <= 1 && is_balanced(root.right)
                && is_balanced(root.left);
    }

    static Node rotate(Node node) {
        if (node == null) {
            return null;
        }
        if (height(node.left) - height(node.right) > 1) {
            // left unbalance
            if (height(node.left.left) - height(node.left.right) > 0) {
                // left -left unbalanced
                return rightrotate(node);
            }
            if (height(node.left.left) - height(node.left.right) < 0) {
                // left right
                node.left = leftrotate(node.left);
                return rightrotate(node);
            }
        }
        if (height(node.right) - height(node.left) > 1) {
            // right balance
            if (height(node.right.right) - height(node.right.left) > 0) {
                // right-right
                return leftrotate(node);
            }
            if (height(node.right.right) - height(node.right.left) < 0) {
                node.right = rightrotate(node.right);
                return leftrotate(node);
            }
        }
        return node;
    }

    static Node leftrotate(Node node) {
        if (node == null || node.right == null) {
            return node;
        }
        Node c = node.right;
        Node t = node.right.left;
        c.left = node;
        node.right = t;

        c.height = Math.max(height(c.left), height(c.right)) + 1;
        node.height = Math.max(height(node.left), height(node.right)) + 1;

        return c;
    }

    static Node rightrotate(Node node) {
        if (node == null || node.left == null) {
            return node;
        }
        Node c = node.left;
        Node t = node.left.right;
        c.right = node;
        node.left = t;

        c.height = Math.max(height(c.left), height(c.right)) + 1;
        node.height = Math.max(height(node.left), height(node.right)) + 1;

        return c;
    }

    static void display(Node node) {
        if (node == null) {
            return;
        }

        display(node.left);
        System.out.print(node.val + " ");
        display(node.right);
    }

    public static void main(String[] args) {
        Node root = null;

        root = insert(root, 10);
        root = insert(root, 20);
        root = insert(root, 30);
        root = insert(root, 40);
        root = insert(root, 50);
        root = insert(root, 25);

        display(root);
        System.out.println("Is Balanced: " + is_balanced(root));
    }

}
