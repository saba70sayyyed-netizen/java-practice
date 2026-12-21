//P26 - TreeSet: sorted, no duplicates, search
//Steps: 1) TreeSet of Integer (sorted, no duplicates) 2) add n numbers 3) print 4) search with Collections.binarySearch on a list copy.
//File: TreeSetDemo.java
import java.util.*;

public class TreeSetDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> set = new TreeSet<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++)
            set.add(sc.nextInt());
        System.out.println(set);
        int key = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>(set);
        int pos = Collections.binarySearch(list, key);
        if (pos >= 0)
            System.out.println("Found at position " + pos);
        else
            System.out.println("Not found");
    }
}
