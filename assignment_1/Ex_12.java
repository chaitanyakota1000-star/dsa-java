package assignment_1;

public class Ex_12 {

    public static void main(String[] args) {

        String arr[] = { "geeksforgeeks", "geeks", "geek", "geezer" };

        String str = "";

        for (int i = 0; i < arr[0].length(); i++) {

            char ch = arr[0].charAt(i);

            boolean match = true;

            for (int j = 1; j < arr.length; j++) {

                if (i >= arr[j].length() || arr[j].charAt(i) != ch) {

                    match = false;
                    break;
                }
            }

            if (match) {

                str += ch;

            } else {

                break;
            }
        }

        System.out.println(str);
    }
}