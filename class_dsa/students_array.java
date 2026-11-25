package class_dsa;

import java.util.*;

class student {
    int info;
    float marks;

    student(int info, float marks) {
        this.info = info;
        this.marks = marks;
    }

}

public class students_array {
    public static void main(String[] args) {
        student[] s = {
                new student(1, 12.3f),
                new student(2, 23.5f),
                new student(3, 34.6f),
                new student(4, 45.0f)
        };
        for (student i : s) {
            System.out.println(i.info + " " + i.marks);
        }
    }

}
/*
 * {1,12.3f},
 * {2,23.5f},
 * {3,34.6f};
 * {4,45.0f};
 */
