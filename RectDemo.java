//P28 - Rectangle area and perimeter
//Steps: 1) class Rectangle (length, breadth) 2) area = l x b 3) perimeter = 2 x (l + b).
//File: RectDemo.java
import java.util.*;

class Rectangle {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double area() {
        return length * breadth;
    }

    double perimeter() {
        return 2 * (length + breadth);
    }
}

public class RectDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        Rectangle r = new Rectangle(sc.nextDouble(), sc.nextDouble());
        System.out.println("Area = " + r.area());
        System.out.println("Perimeter = " + r.perimeter());
    }
}
