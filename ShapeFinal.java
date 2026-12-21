//P34 - Interface Shape, Circle and Sphere area with final
//Steps: 1) interface Shape with area() 2) Circle and Sphere implement it 3) use final double PI so it cannot change.
//File: ShapeFinal.java
import java.util.*;

interface Shape {
    double area();
}

class Circle implements Shape {
    final double PI = 3.14;
    double r;

    Circle(double r) {
        this.r = r;
    }

    public double area() {
        return PI * r * r;
    }
}

class Sphere implements Shape {
    final double PI = 3.14;
    double r;

    Sphere(double r) {
        this.r = r;
    }

    public double area() {
        return 4 * PI * r * r;
    }
}

public class ShapeFinal {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        Shape c = new Circle(sc.nextDouble());
        Shape s = new Sphere(sc.nextDouble());
        System.out.println("Circle area = " + c.area());
        System.out.println("Sphere area = " + s.area());
    }
}
