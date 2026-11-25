package assignment_1;

public class Ex_3 {
    public static void main(String args[]) {
        String str = "0011";

        int integer = Integer.parseInt(str, 2);
        System.out.println(integer);

        if (integer % 3 == 0) {
            System.out.println("this is divisible by 3");
        } else {
            System.out.println("not divisible by 3");
        }
    }
}
