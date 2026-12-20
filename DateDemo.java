//P20 - MyDate with InvalidDateException
//Steps: 1) class InvalidDateException 2) check month 1-12, day within that month (leap year for February) 3) throw if invalid 4) catch and print. Input like 12 15 2015.
//File: DateDemo.java
import java.util.*;

class InvalidDateException extends Exception {
    InvalidDateException(String msg) {
        super(msg);
    }
}

class MyDate {
    int day, month, year;

    void accept(int d, int m, int y) throws InvalidDateException {
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if ((y % 4 == 0 && y % 100 != 0) || y % 400 == 0)
            days[1] = 29;
        if (m < 1 || m > 12 || d < 1 || d > days[m - 1])
            throw new InvalidDateException("InvalidDateException");
        day = d;
        month = m;
        year = y;
    }

    void display() {
        System.out.println(day + "-" + month + "-" + year);
    }
}

public class DateDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        MyDate d = new MyDate();
        try {
            d.accept(sc.nextInt(), sc.nextInt(), sc.nextInt());
            d.display();
        } catch (InvalidDateException e) {
            System.out.println(e.getMessage());
        }
    }
}
