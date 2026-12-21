//P43 - Interface Operation with PI, Circle and Cylinder
//Steps: 1) interface Operation with PI = 3.142, area(), volume() 2) Circle and Cylinder implement it 3) print area and volume.
//File: OperationDemo.java
import java.util.*;

interface Operation {
    double PI = 3.142;
    double area();
    double volume();
}

class Circle implements Operation {
    double r;

    Circle(double r) {
        this.r = r;
    }

    public double area() {
        return PI * r * r;
    }

    public double volume() {
        return 0;
    }
}

class Cylinder implements Operation {
    double r, h;

    Cylinder(double r, double h) {
        this.r = r;
        this.h = h;
    }

    public double area() {
        return 2 * PI * r * (r + h);
    }

    public double volume() {
        return PI * r * r * h;
    }
}

public class OperationDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        Circle c = new Circle(sc.nextDouble());
        Cylinder cy = new Cylinder(sc.nextDouble(), sc.nextDouble());
        System.out.println("Circle area = " + c.area());
        System.out.println("Cylinder area = " + cy.area() + " volume = " + cy.volume());
    }
}
