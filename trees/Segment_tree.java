package trees;

public class Segment_tree {
    static class Node {
        int data;
        int start_interval;
        int end_interval;
        Node right;
        Node left;

        Node(int start_interval, int end_interval) {
            this.start_interval = start_interval;
            this.end_interval = end_interval;
        }
    }

    static Node build(int arr[], Node root, int start, int end) {
        if (start == end) {
            Node node = new Node(start, end);
            node.data = arr[start];
            return node;

        }
        Node node = new Node(start, end);
        int mid = (start + end) / 2;
        node.left = build(arr, node.left, start, mid);
        node.right = build(arr, node.right, mid + 1, end);

        node.data = node.left.data + node.right.data;

        return node;

    }

    static int sum(Node N1, int start_interval, int end_interval, int target_start, int target_end, int sum) {

        // case 1 complete overlapping
        if (N1.start_interval >= target_start && N1.end_interval <= target_end) {
            sum += N1.data;
            return sum;
        }
        // case 2 no overlapping
        if (N1.end_interval < target_start || target_end < N1.start_interval) {
            return sum;
        }
        // case 3 partial overlapping

        int left_end = (N1.start_interval + N1.end_interval) / 2;

        int left_sum = sum(N1.left, N1.start_interval, left_end, target_start, target_end, sum);
        int right_sum = sum(N1.right, left_end + 1, N1.end_interval, target_start, target_end, sum);

        return left_sum + right_sum;

    }

    static int update(Node node, int target, int target_data) {

        if (node.start_interval <= target && node.end_interval >= target) {
            if (node.start_interval == target && node.end_interval == target) {
                node.data = target_data;
                return node.data;
            } else {
                node.left.data = update(node.left, target, target_data);
                node.right.data = update(node.right, target, target_data);
                node.data = node.left.data + node.right.data;
                return node.data;
            }
        }
        return node.data;
    }

    static void display(Node node) {

        if (node == null) {
            return;
        }

        display(node.right);

        System.out.println(
                "[" + node.start_interval + "," + node.end_interval +
                        "] = " + node.data);

        display(node.left);
    }

    public static void main(String[] args) {
        int arr[] = { 3, 8, 7, 6, -2, -8, 4, 9 };
        Node root = build(arr, null, 0, arr.length - 1);
        int sum = sum(root, 0, 0, 2, 6, 0);
        int new_sum = update(root, 3, 14);
        System.out.println(sum);
        System.out.println(new_sum);
        display(root);

    }

}
