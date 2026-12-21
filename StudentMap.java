//P53 - Student names and roll numbers: add, remove, search
//Steps: 1) HashMap name to roll 2) menu: add (refuse duplicate), remove, search, exit 3) loop until exit.
//File: StudentMap.java
import java.util.*;

public class StudentMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> map = new HashMap<>();
        int ch;
        do {
            System.out.println("1-Add 2-Remove 3-Search 4-Exit");
            ch = sc.nextInt();
            if (ch == 1) {
                String name = sc.next();
                int roll = sc.nextInt();
                if (map.containsKey(name))
                    System.out.println("Duplicate");
                else
                    map.put(name, roll);
            } else if (ch == 2) {
                map.remove(sc.next());
            } else if (ch == 3) {
                String name = sc.next();
                if (map.containsKey(name))
                    System.out.println("Roll = " + map.get(name));
                else
                    System.out.println("Not found");
            }
        } while (ch != 4);
    }
}
