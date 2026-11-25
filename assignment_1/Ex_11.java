package assignment_1;

public class Ex_11 {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 7, 5 };
        int target = 12;
        int sum = 0;
        int start = 0;
        boolean found = false;

        for (int end = 0; end < arr.length; end++) {
            sum += arr[end];
            while (sum > target) {
                sum -= arr[start];
                start++;
            }
            if (sum == target) {
                System.out.println("[" + (start + 1) + "," + (end + 1) + "]");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("[-1]");
        }

    }

}
