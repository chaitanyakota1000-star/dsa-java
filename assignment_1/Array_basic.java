package assignment_1;

import java.util.*;

class Array_basic {
    public static void main(String[] args) {
        int a[] = new int[3];
        a[0] = 1;
        a[1] = 2;
        a[2] = 3;
        for (int i : a) {
            System.out.println(i);

        }
        int b[];// this will runs at compile time
        b = new int[2];// this will runs at run time allocation
        b[0] = 0;
        b[1] = 1;

        for (int i : b) {
            System.out.println(i);
        }
        String c[] = new String[3];
        System.out.println(c[0]);

        int d[] = new int[5];
        d[0] = 0;
        d[1] = 1;
        d[2] = 2;
        d[3] = 3;
        d[4] = 4;
        for (int i = 0; i < d.length; i++) {
            System.out.print(d[i] + " ");

        }
        System.out.println(Arrays.toString(d));

        Scanner sc = new Scanner(System.in);
        int e[] = new int[5];
        for (int i = 0; i < e.length; i++) {
            System.out.println("enter the element: " + (i + 1));
            e[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(e));

    }
}