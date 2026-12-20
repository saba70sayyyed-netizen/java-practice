//P25 - Area of Cylinder and Circle using super
//Steps: 1) class Circle with area() 2) Cylinder extends Circle, constructor calls super(r) 3) Cylinder area = 2 x circle area (super.area()) + side area.
//File: CylinderDemo.java
import java.util.*;

class Circle {
    double r;

    Circle(double r) {
        this.r = r;
    }

    double area() {
        return 3.14 * r * r;
    }
}

class Cylinder extends Circle {
    double h;

    Cylinder(double r, double h) {
        super(r);
        this.h = h;
    }

    double area() {
        return 2 * super.area() + 2 * 3.14 * r * h;
    }
}

public class CylinderDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        double h = sc.nextDouble();
        System.out.println("Circle area = " + new Circle(r).area());
        System.out.println("Cylinder area = " + new Cylinder(r, h).area());
    }
}
