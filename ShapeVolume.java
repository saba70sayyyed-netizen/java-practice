//P15 - Abstract Shape, Sphere, Cylinder
//Steps: 1) abstract Shape with area() and volume() 2) Sphere overrides both 3) Cylinder overrides both 4) print.
//File: ShapeVolume.java
import java.util.*;

abstract class Shape {
    abstract double area();
    abstract double volume();
}

class Sphere extends Shape {
    double r;

    Sphere(double r) {
        this.r = r;
    }

    double area() {
        return 4 * 3.14 * r * r;
    }

    double volume() {
        return 4.0 / 3 * 3.14 * r * r * r;
    }
}

class Cylinder extends Shape {
    double r, h;

    Cylinder(double r, double h) {
        this.r = r;
        this.h = h;
    }

    double area() {
        return 2 * 3.14 * r * (r + h);
    }

    double volume() {
        return 3.14 * r * r * h;
    }
}

public class ShapeVolume {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        Shape s = new Sphere(sc.nextDouble());
        Shape c = new Cylinder(sc.nextDouble(), sc.nextDouble());
        System.out.println("Sphere " + s.area() + " " + s.volume());
        System.out.println("Cylinder " + c.area() + " " + c.volume());
    }
}
