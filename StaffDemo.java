//P9 - Abstract class Staff
//Steps: 1) abstract Staff with abstract calculateSalary() 2) FullTimeStaff: salary + 8% hra + 5% da 3) PartTimeStaff: hours x rate 4) ask choice, store in a list, print both groups.
//File: StaffDemo.java
import java.util.*;

abstract class Staff {
    String name, address;
    abstract double calculateSalary();
}

class FullTimeStaff extends Staff {
    String department;
    double salary, hra, da;

    FullTimeStaff(String name, String address, String department, double salary) {
        this.name = name;
        this.address = address;
        this.department = department;
        this.salary = salary;
        hra = 0.08 * salary;
        da = 0.05 * salary;
    }

    double calculateSalary() {
        return salary + hra + da;
    }
}

class PartTimeStaff extends Staff {
    int hours;
    double rate;

    PartTimeStaff(String name, String address, int hours, double rate) {
        this.name = name;
        this.address = address;
        this.hours = hours;
        this.rate = rate;
    }

    double calculateSalary() {
        return hours * rate;
    }
}

public class StaffDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Staff> list = new ArrayList<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int ch = sc.nextInt();
            String name = sc.next();
            String addr = sc.next();
            if (ch == 1)
                list.add(new FullTimeStaff(name, addr, sc.next(), sc.nextDouble()));
            else
                list.add(new PartTimeStaff(name, addr, sc.nextInt(), sc.nextDouble()));
        }
        System.out.println("Full time staff:");
        for (Staff s : list)
            if (s instanceof FullTimeStaff)
                System.out.println(s.name + " " + s.address + " " + s.calculateSalary());
        System.out.println("Part time staff:");
        for (Staff s : list)
            if (s instanceof PartTimeStaff)
                System.out.println(s.name + " " + s.address + " " + s.calculateSalary());
    }
}
