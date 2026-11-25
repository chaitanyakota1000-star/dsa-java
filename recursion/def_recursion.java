package recursion;

public class def_recursion {
    public static void main(String[] args) {
        print1(1);// calling the function of print1
        // while the function is not finished execution it will remains in stack.call
        // stack is executed.the main remain in stack waiting for the return output
        /*
         * print(5) returns
         * print(4) returns
         * print(3) returns
         * print(2) returns
         * print(1) returns
         * main() ends
         */

    }

    static void print1(int n) {
        System.out.println(n);
        print2(2);
    }

    static void print2(int n) {
        System.out.println(n);
        print3(3);
    }

    static void print3(int n) {
        System.out.println(n);
        print4(4);
    }

    static void print4(int n) {
        System.out.println(n);
        print5(5);
    }

    static void print5(int n) {
        System.out.println(n);// print5() finishes execution and its stack frame is popped.
        // Control returns to print4() at the point immediately after the call to
        // print5().
        // it is different from other because it doesnot has the calling function
        // so it return to which the this function is called means it goes to print4 to
        // check whether it has remain anything
        // like it travel back to execution in reverse direction .so it finally goes
        // into the stack

    }
}
// if we want to write for 100 we need to write the method 100 times so it
// difficult
// instead of writing the multiple times we can call it again and again thats
// why recursion plays a important role
