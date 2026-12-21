//P57 - LinkedList of Strings: add at end, delete first, reverse display
//Steps: 1) LinkedList of String 2) addLast 3) removeFirst 4) descendingIterator prints reverse.
//File: StringLinkedList.java
import java.util.*;

public class StringLinkedList {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        list.addLast("Orange");
        list.removeFirst();
        System.out.println(list);
        Iterator<String> it = list.descendingIterator();
        while (it.hasNext())
            System.out.println(it.next());
    }
}
