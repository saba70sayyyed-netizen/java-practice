//P5 - Rectangle, Square, Circle with interface
//Steps: 1) interface Shape with area() 2) Rectangle implements Shape 3) Square extends Rectangle (same side twice) 4) Circle implements Shape 5) print areas.
//File: ShapeDemo.java
import java.util.*;

interface Shape {
    double area();
}

class Rectangle implements Shape {
    double l, b;

    Rectangle(double l, double b) {
        this.l = l;
        this.b = b;
    }

    public double area() {
        return l * b;
    }
}

class Square extends Rectangle {
    Square(double s) {
        super(s, s);
    }
}

class Circle implements Shape {
    double r;

    Circle(double r) {
        this.r = r;
    }

    public double area() {
        return 3.14 * r * r;
    }
}

public class ShapeDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        Rectangle r = new Rectangle(sc.nextDouble(), sc.nextDouble());
        Square s = new Square(sc.nextDouble());
        Circle c = new Circle(sc.nextDouble());
        System.out.println("Rectangle area = " + r.area());
        System.out.println("Square area = " + s.area());
        System.out.println("Circle area = " + c.area());
    }
}
