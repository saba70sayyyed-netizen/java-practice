//P22 - ArrayList of cities: add, display, remove all
//Steps: 1) ArrayList of String 2) add n cities 3) print list 4) clear() to remove all.
//File: CityList.java
import java.util.*;

public class CityList {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++)
            list.add(sc.next());
        System.out.println(list);
        list.clear();
        System.out.println("After removing: " + list);
    }
}
