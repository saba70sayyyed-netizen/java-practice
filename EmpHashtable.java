//P6 - Hashtable of employee name and salary
//Steps: 1) create Hashtable 2) put name and salary 3) print all 4) search a name with containsKey.
//File: EmpHashtable.java
import java.util.*;

public class EmpHashtable {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        Hashtable<String, Double> h = new Hashtable<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++)
            h.put(sc.next(), sc.nextDouble());
        for (String k : h.keySet())
            System.out.println(k + " " + h.get(k));
        String key = sc.next();
        if (h.containsKey(key))
            System.out.println("Salary = " + h.get(key));
        else
            System.out.println("Not found");
    }
}
