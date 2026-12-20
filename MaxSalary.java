//P8 - Employee with maximum salary
//Steps: 1) class Employee 2) array of n employees 3) read, and remember the index of the biggest salary 4) print that name.
//File: MaxSalary.java
import java.util.*;

class Employee {
    int id;
    String name;
    double salary;
}

public class MaxSalary {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Employee[] e = new Employee[n];
        int max = 0;
        for (int i = 0; i < n; i++) {
            e[i] = new Employee();
            e[i].id = sc.nextInt();
            e[i].name = sc.next();
            e[i].salary = sc.nextDouble();
            if (e[i].salary > e[max].salary)
                max = i;
        }
        System.out.println("Max salary: " + e[max].name);
    }
}
