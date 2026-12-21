//P27 - MyDate in dd-mm-yy using this
//Steps: 1) class MyDate (dd, mm, yy) 2) default and parameterized constructors 3) display with this.
//File: MyDateDemo.java
import java.util.*;

class MyDate {
    int dd, mm, yy;

    MyDate() {
        this.dd = 1;
        this.mm = 1;
        this.yy = 0;
    }

    MyDate(int dd, int mm, int yy) {
        this.dd = dd;
        this.mm = mm;
        this.yy = yy;
    }

    void display() {
        System.out.println(this.dd + "-" + this.mm + "-" + this.yy);
    }
}

public class MyDateDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        new MyDate().display();
        new MyDate(sc.nextInt(), sc.nextInt(), sc.nextInt()).display();
    }
}
