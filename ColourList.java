//P40 - LinkedList of colours with Iterator and ListIterator
//Steps: 1) LinkedList of 4 colours 2) Iterator forward 3) ListIterator backward starting at the end 4) addAll another list after blue.
//File: ColourList.java
import java.util.*;

public class ColourList {
    public static void main(String[] args) {
        LinkedList<String> c = new LinkedList<>();
        c.add("red");
        c.add("blue");
        c.add("yellow");
        c.add("orange");

        Iterator<String> it = c.iterator();
        while (it.hasNext())
            System.out.println(it.next());

        ListIterator<String> li = c.listIterator(c.size());
        while (li.hasPrevious())
            System.out.println(li.previous());

        LinkedList<String> d = new LinkedList<>();
        d.add("pink");
        d.add("green");
        c.addAll(c.indexOf("blue") + 1, d);
        System.out.println(c);
    }
}
