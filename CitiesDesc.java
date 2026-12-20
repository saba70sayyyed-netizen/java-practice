//P4 - Cities in descending order
//Steps: 1) read n 2) read n city names into an array 3) sort with reverseOrder 4) print.
//File: CitiesDesc.java
import java.util.*;

public class CitiesDesc {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] c = new String[n];
        for (int i = 0; i < n; i++)
            c[i] = sc.next();
        Arrays.sort(c, Collections.reverseOrder());
        for (int i = 0; i < n; i++)
            System.out.println(c[i]);
    }
}
