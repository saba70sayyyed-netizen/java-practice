//P46 - Sort a HashMap by keys
//Steps: 1) fill a HashMap 2) print before 3) copy into a TreeMap (keys sorted automatically) 4) print after.
//File: SortHashMap.java
import java.util.*;

public class SortHashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> map = new HashMap<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++)
            map.put(sc.nextInt(), sc.next());
        System.out.println("Before: " + map);
        TreeMap<Integer, String> sorted = new TreeMap<>(map);
        System.out.println("After: " + sorted);
    }
}
