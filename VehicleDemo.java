//P30 - Vehicle, LightMotorVehicle, HeavyMotorVehicle
//Steps: 1) base class Vehicle (company, price) 2) Light adds mileage, Heavy adds capacity 3) ask type first, create that object 4) display all.
//File: VehicleDemo.java
import java.util.*;

class Vehicle {
    String company;
    double price;

    void display() {
        System.out.println(company + " " + price);
    }
}

class LightMotorVehicle extends Vehicle {
    double mileage;

    void display() {
        super.display();
        System.out.println("Mileage " + mileage);
    }
}

class HeavyMotorVehicle extends Vehicle {
    double capacityInTons;

    void display() {
        super.display();
        System.out.println("Capacity " + capacityInTons + " tons");
    }
}

public class VehicleDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Vehicle[] v = new Vehicle[n];
        for (int i = 0; i < n; i++) {
            int ch = sc.nextInt();
            if (ch == 1) {
                LightMotorVehicle l = new LightMotorVehicle();
                l.company = sc.next();
                l.price = sc.nextDouble();
                l.mileage = sc.nextDouble();
                v[i] = l;
            } else {
                HeavyMotorVehicle h = new HeavyMotorVehicle();
                h.company = sc.next();
                h.price = sc.nextDouble();
                h.capacityInTons = sc.nextDouble();
                v[i] = h;
            }
        }
        for (int i = 0; i < n; i++)
            v[i].display();
    }
}
