//P52 - Student names from command line with Iterator and ListIterator
//Steps: 1) names come in args 2) put into an ArrayList 3) Iterator forward 4) ListIterator forward then backward. Run: java StudentNames Anu Ravi Sana
//File: StudentNames.java
import java.util.*;

public class StudentNames {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        for (int i = 0; i < args.length; i++)
            list.add(args[i]);

        Iterator<String> it = list.iterator();
        while (it.hasNext())
            System.out.println(it.next());

        ListIterator<String> li = list.listIterator();
        while (li.hasNext())
            System.out.println(li.next());
        while (li.hasPrevious())
            System.out.println(li.previous());
    }
}
