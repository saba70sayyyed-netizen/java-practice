//P21 - Student class with constructors and this
//Steps: 1) class Student (rollno, name, percentage) 2) default constructor 3) parameterized constructor with this 4) overloaded constructor 5) read 5 students and print.
//File: StudentDemo.java
import java.util.*;

class Student {
    int rollno;
    String name;
    double percentage;

    Student() {
        rollno = 0; name = "NA"; percentage = 0;
    }

    Student(int rollno, String name, double percentage) {
        this.rollno = rollno;
        this.name = name;
        this.percentage = percentage;
    }

    Student(int rollno, String name) {
        this.rollno = rollno;
        this.name = name;
    }

    void display() {
        System.out.println(rollno + " " + name + " " + percentage);
    }
}

public class StudentDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        Student[] s = new Student[5];
        for (int i = 0; i < 5; i++)
            s[i] = new Student(sc.nextInt(), sc.next(), sc.nextDouble());
        for (int i = 0; i < 5; i++)
            s[i].display();
    }
}
