//P3 - Class Person, constructors, this
//Steps: 1) class Person with 4 variables 2) default constructor 3) parameterized constructor using this 4) another constructor with fewer inputs (overload) 5) read 5 persons and print.
//File: PersonDemo.java
import java.util.*;

class Person {
    int pid, age;
    String pname, gender;

    Person() {
        pid = 0; pname = "NA"; age = 0; gender = "NA";
    }

    Person(int pid, String pname, int age, String gender) {
        this.pid = pid;
        this.pname = pname;
        this.age = age;
        this.gender = gender;
    }

    Person(int pid, String pname) {
        this.pid = pid;
        this.pname = pname;
    }

    void display() {
        System.out.println(pid + " " + pname + " " + age + " " + gender);
    }
}

public class PersonDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        Person[] p = new Person[5];
        for (int i = 0; i < 5; i++)
            p[i] = new Person(sc.nextInt(), sc.next(), sc.nextInt(), sc.next());
        for (int i = 0; i < 5; i++)
            p[i].display();
    }
}
