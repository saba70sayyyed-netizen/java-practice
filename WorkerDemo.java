//P33 - Employee and Worker with maximum total salary
//Steps: 1) Employee (id, name, department, salary) with default and parameterized constructors 2) Worker extends Employee with private bonus 3) accept and display in both 4) find max of salary + bonus.
//File: WorkerDemo.java
import java.util.*;

class Employee {
    int id;
    String name, department;
    double salary;

    Employee() {
    }

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void accept(Scanner sc) {
        id = sc.nextInt();
        name = sc.next();
        department = sc.next();
        salary = sc.nextDouble();
    }

    void display() {
        System.out.println(id + " " + name + " " + department + " " + salary);
    }
}

class Worker extends Employee {
    private double bonus;

    void accept(Scanner sc) {
        super.accept(sc);
        bonus = sc.nextDouble();
    }

    double total() {
        return salary + bonus;
    }

    void display() {
        super.display();
        System.out.println("Bonus " + bonus + " Total " + total());
    }
}

public class WorkerDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Worker[] w = new Worker[n];
        int max = 0;
        for (int i = 0; i < n; i++) {
            w[i] = new Worker();
            w[i].accept(sc);
            if (w[i].total() > w[max].total())
                max = i;
        }
        w[max].display();
    }
}
