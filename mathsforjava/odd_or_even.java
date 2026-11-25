package mathsforjava;
//finding the even or odd

public class odd_or_even {
    public static void main(String args[]) {
        int n = 1000;
        boolean res = checker_odd(n);
        System.out.println(res);
    }

    static boolean checker_odd(int n) {
        return (n & 1) == 1;// this is and gate
    }
}

// and gate , using with a number will give same number so using 00000001 --->
// this get last number , if it get 1 then it is odd
