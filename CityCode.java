//P56 - City names and STD codes: add, remove, search
//Steps: same as P53, but city to STD code.
//File: CityCode.java
import java.util.*;

public class CityCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> map = new HashMap<>();
        int ch;
        do {
            System.out.println("1-Add 2-Remove 3-Search 4-Exit");
            ch = sc.nextInt();
            if (ch == 1) {
                String city = sc.next();
                int code = sc.nextInt();
                if (map.containsKey(city))
                    System.out.println("Duplicate");
                else
                    map.put(city, code);
            } else if (ch == 2) {
                map.remove(sc.next());
            } else if (ch == 3) {
                String city = sc.next();
                if (map.containsKey(city))
                    System.out.println("Code = " + map.get(city));
                else
                    System.out.println("Not found");
            }
        } while (ch != 4);
    }
  }
