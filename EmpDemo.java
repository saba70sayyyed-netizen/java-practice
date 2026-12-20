//P14 - Employee, Manager, Scientist
//Steps: 1) base class Employee (code, name) 2) Manager and Scientist extend it with their own fields 3) read n employees, ask type 4) display with super.display().
//File: EmpDemo.java
import java.util.*;

class Employee {
    int empcode;
    String empname;

    void display() {
        System.out.println(empcode + " " + empname);
    }
}

class Manager extends Employee {
    String designation;
    double clubDues;

    void display() {
        super.display();
        System.out.println("Manager " + designation + " " + clubDues);
    }
}

class Scientist extends Employee {
    String deptname;
    int publications;

    void display() {
        super.display();
        System.out.println("Scientist " + deptname + " " + publications);
    }
}

public class EmpDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Employee[] e = new Employee[n];
        for (int i = 0; i < n; i++) {
            int ch = sc.nextInt();
            if (ch == 1) {
                Manager m = new Manager();
                m.empcode = sc.nextInt();
                m.empname = sc.next();
                m.designation = sc.next();
                m.clubDues = sc.nextDouble();
                e[i] = m;
            } else {
                Scientist s = new Scientist();
                s.empcode = sc.nextInt();
                s.empname = sc.next();
                s.deptname = sc.next();
                s.publications = sc.nextInt();
                e[i] = s;
            }
        }
        for (int i = 0; i < n; i++)
            e[i].display();
    }
}
