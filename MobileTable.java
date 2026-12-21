//P29 - Hashtable of mobile number and name with Enumeration
//Steps: 1) Hashtable of mobile and name 2) get keys() as Enumeration 3) loop with hasMoreElements and nextElement.
//File: MobileTable.java
import java.util.*;

public class MobileTable {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        Hashtable<String, String> h = new Hashtable<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++)
            h.put(sc.next(), sc.next());
        Enumeration<String> e = h.keys();
        while (e.hasMoreElements()) {
            String k = e.nextElement();
            System.out.println(k + " " + h.get(k));
        }
    }
}
